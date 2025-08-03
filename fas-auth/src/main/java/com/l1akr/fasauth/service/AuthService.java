package com.l1akr.fasauth.service;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.l1akr.fas_common.dao.UserMapperImpl;
import com.l1akr.fas_common.pojo.po.UserPO;
import com.l1akr.fas_common.util.JwtProvider;
import com.l1akr.fas_common.util.SMSProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class AuthService {

    public final SMSProvider smsProvider;

    private final RedisTemplate<String, Object> redisTemplate;

    private final UserMapperImpl userMapper;

    private final JwtProvider jwtProvider;

    public AuthService(SMSProvider smsProvider,
                       RedisTemplate<String, Object> redisTemplate,
                       UserMapperImpl userMapper,
                       JwtProvider jwtProvider) {
        this.smsProvider = smsProvider;
        this.redisTemplate = redisTemplate;
        this.userMapper = userMapper;
        this.jwtProvider = jwtProvider;
    }

    /**
     * 发送验证码
     * @param phone
     */
    public void sendSMS(String phone) {
        smsProvider.sendSMS(builder -> builder
                .phoneNumber(phone)
                .callback(
                        new SMSProvider.SMSCallback() {
                            @Override
                            public void onReceivedCode(String code, String requestId) {
                                log.info("sms:{}, requestId:{}", code, requestId);
                                // 添加code到缓存，等待下一步登录使用
                                redisTemplate.opsForValue().set("sms:" + phone, code, 300, TimeUnit.SECONDS);
                            }

                            @Override
                            public void onException(Exception e) {
                                log.error("send sms failed as {}", e.getMessage(), e);
                            }
                        }
                )
                .build());
    }

    /**
     * 验证登录
     * @param phone
     * @param verifyCode
     * @return token
     */
    public String login(String phone, String verifyCode) throws Exception {
        checkCode(phone, verifyCode);
        /**
         * 登录成功
         * 首先删除缓存
         * 判断用户是否已注册，没有则注册
         * 生成Jwt令牌，并将其缓存至Redis。过期时间7d
         *
         */
        redisTemplate.delete("sms:" + phone);

        QueryWrapper<UserPO> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("telephone", phone);
        UserPO targetUser = userMapper.selectOne(userQueryWrapper);
        Long snowId;
        if (targetUser == null) {
            // 开始注册
            UserPO user = new UserPO();
            user.setTelephone(phone);
            user.initTime();
            register(user, false, null); // 已经验证过，不需要再次验证
            snowId = user.snowId;
        } else {
            snowId = targetUser.snowId;
        }
        String subject = snowId.toString();
        String jwtToken = jwtProvider.generateToken(subject, null);
        log.info("{}:{} login success, jwtToken:{}", phone, snowId, jwtToken);
        String key = "user:session:" + snowId;
        redisTemplate.opsForValue().set(key, jwtToken, 7, TimeUnit.DAYS); // 设置过期时长7d
        return jwtToken;
    }

    /**
     * 用户注册
     * @param user
     * @return
     */
    public UserPO register(UserPO user, Boolean needCheckCode, String code) {
        String phone = user.getTelephone();
        if (needCheckCode) {
            // 验证码验证逻辑
            checkCode(phone, code);
        }
        QueryWrapper<UserPO> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("telephone", phone);
        if (userMapper.selectOne(userQueryWrapper) != null) {
            throw new RuntimeException("该号码已经被注册过");
        }
        // 没有注册过则添加snowId
        user.setSnowId(IdWorker.getId());
        user.initTime();
        int infectedRows = userMapper.insert(user);
        if (infectedRows <= 0) {
            throw new RuntimeException("用户注册失败");
        }
        log.info("{}:{} register success", phone, user.snowId);
        return user;
    }

    /**
     * 用户登出
     * @param snowId
     */
    public void logout(Long snowId) {
        /**
         * 登出只需要将缓存中对应用户的JwtToken清除即可
         */
        String key = "user:session:" + snowId;
        if (redisTemplate.delete(key)) {
            log.info("{} logout success", snowId);
        }
    }

    public String status(Long id) {
        Object obj = redisTemplate.opsForValue().get("user:session:" + id);
        if (obj == null) {
            return "offline";
        }
        return "online";
    }

    /**
     * 检测token是否合法
     * 支持源文与Base64两种格式
     * @param token
     * @return
     */
    public String isPositiveToken(String token) {
        try {
            DecodedJWT decodedJWT = jwtProvider.validateAndParse(token);
            if (decodedJWT == null) {
                return "inactive";
            }
            String id = decodedJWT.getSubject();
            String key = "user:session:" + id;
            Object obj = redisTemplate.opsForValue().get(key);
            if (obj == null) {
                return "inactive";
            }
            return "active";
        } catch (Exception e) {
            return "inactive";
        }
    }


    private boolean checkCode(String phone, String code) {
        Object result = redisTemplate.opsForValue().get("sms:" + phone);
        if (result == null) {
            throw new RuntimeException("验证码已失效");
        }
        String targetCode = (String) result;
        if (!StringUtils.hasText(code)) {
            throw new RuntimeException("验证码已失效");
        }
        if (!code.equals(targetCode)) {
            throw new RuntimeException("验证码错误");
        }
        return true;
    }



}
