package com.l1akr.fasauth.controller;

import com.l1akr.fas_common.Result;
import com.l1akr.fas_common.pojo.po.UserPO;
import com.l1akr.fas_common.pojo.vo.UserLoginVO;
import com.l1akr.fas_common.pojo.vo.UserRegisterVO;
import com.l1akr.fasauth.service.AuthService;
import fas.user.User;
import fas.user.UserServiceGrpc;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class AuthController {

    public static final String TAG = "AuthController";

    @GrpcClient("fas-user-service")
    private UserServiceGrpc.UserServiceBlockingStub fasUserBlockingStub;

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("health")
    public String health() {
        return "health";
    }

    @GetMapping("/test")
    public String test() {
        User.GetUserByTelephoneRequest request = User.GetUserByTelephoneRequest.newBuilder()
                        .setTelephone("12345678901")
                                .build();
        User.GetUserByTelephoneResponse getUserByTelephoneResponse = fasUserBlockingStub.getUserByTelephone(request);
        return getUserByTelephoneResponse.getUser().getId();
    }

    /**
     * 发送验证短信
     * @param phone
     * @return Result<Void>
     * @throws Exception
     */
    @GetMapping("/sendSms")
    public Result<Void> sendSMS(@RequestParam("phone") String phone) throws Exception {
        log.info("send sms to phone: {}", phone);
        if (!StringUtils.hasText(phone)) {
            throw new Exception("请提供手机号");
        }
        authService.sendSMS(phone);
        return Result.success(null);
    }

    /**
     * 登录接口
     * 用户如果没有注册，会自动注册后再进行登录
     * @param userLoginVO
     * @return Result<String>
     * @throws Exception
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody UserLoginVO userLoginVO) throws Exception {
        String code = userLoginVO.getCode();
        String phone = userLoginVO.getPhone();
        if (!StringUtils.hasText(code) || !StringUtils.hasText(phone)) {
            throw new IllegalArgumentException("请提供手机号以及验证码");
        }
        String token = authService.login(phone, code);
        return Result.success(token);
    }

    /**
     * 用户注册
     * @param userRegisterVO
     * @return Result<String>
     * @throws Exception
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody UserRegisterVO userRegisterVO) throws Exception {
        String phone = userRegisterVO.getPhone();
        String code = userRegisterVO.getCode();
        if (!StringUtils.hasText(phone)) throw new Exception("请提供手机号");
        if (!StringUtils.hasText(code)) throw new Exception("请提供验证啊");
        UserPO userPO = new UserPO();
        userPO.setTelephone(phone);
        authService.register(userPO, true, code);
        return Result.success(null);
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestParam("id") Long id) throws Exception {
        authService.logout(id);
        return Result.success(null);
    }

    /**
     * 获取指定用户登录状态
     * @param id
     * @return
     * @throws Exception
     */
    @PostMapping("/status")
    public Result<String> status(Long id) throws Exception {
        return Result.success(authService.status(id));
    }

    /**
     * =========================================
     * 内部接口
     * =========================================
     */

    @GetMapping("/inner/isPositiveToken")
    public Result<String> isPositiveToken(@RequestParam("token") String token) {
        if (!StringUtils.hasText(token)) {
            return Result.success("inactive");
        }
        return Result.success(authService.isPositiveToken(token));
    }

}