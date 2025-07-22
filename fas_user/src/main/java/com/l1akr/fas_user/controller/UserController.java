package com.l1akr.fas_user.controller;

import com.l1akr.fas_common.Result;
import com.l1akr.fas_common.pojo.po.UserPO;
import com.l1akr.fas_common.pojo.vo.UserAddVO;
import com.l1akr.fas_user.annotation.Logging;
import com.l1akr.fas_user.pojo.vo.UserToUpdateDataVO;
import com.l1akr.fas_user.pojo.vo.UserUpdateVO;
import com.l1akr.fas_user.properties.FasUserProperties;
import com.l1akr.fas_user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
public class UserController {

    private static final String HEALTH_PATH = "/health";
    private static final String GET_USER_PATH = "/user/info";
    private static final String ADD_USER_PATH = "/user/add";
    private static final String UPDATE_USER_PATH = "/user/update";
    private static final String DELETE_USER_PATH = "/user/delete";

    private final FasUserProperties fasUserProperties;
    private final UserService userService;

    public UserController(FasUserProperties fasUserProperties, UserService userService) {
        this.fasUserProperties = fasUserProperties;
        this.userService = userService;
    }

    @GetMapping(HEALTH_PATH)
    @Logging(message = HEALTH_PATH)
    @Operation(summary = "心跳")
    public Result<String> health() {
        return Result.success(fasUserProperties.getHealthBeat());
    }

    @GetMapping(GET_USER_PATH)
    @Logging(message = GET_USER_PATH)
    @Operation(summary = "根据ID或Telephone获取用户信息")
    public Result<UserPO> getUserInfo(
            @RequestParam(value = "id", required = false) String id,
            @RequestParam(value = "telephone", required = false) String telephone
    ) {
        if (!StringUtils.hasText(id) && !StringUtils.hasText(telephone)) {
            throw new IllegalArgumentException("请设置查询参数");
        }
        UserPO userPO = new UserPO();
        if (StringUtils.hasText(id)) userPO.id = Integer.parseInt(id);
        if (StringUtils.hasText(telephone)) userPO.telephone = telephone;
        return Result.success(userService.getUserInfo(userPO));
    }

    @PostMapping(ADD_USER_PATH)
    @Logging(message = ADD_USER_PATH)
    @Operation(summary = "根据UserAddVO添加新用户")
    public Result<String> addUser(@RequestBody UserAddVO userVO) {
        String telephone = userVO.telephone;
        String username = userVO.username;
        String password = userVO.password;
        Boolean sex = userVO.sex;
        Boolean deletable = userVO.deletable;
        if (!StringUtils.hasText(telephone)) {
            throw new RuntimeException("请输入手机号");
        }
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new RuntimeException("请输入用户或密码");
        }

        userService.addUser(userVO);
        return Result.success("添加成功");
    }

    /**
     * 只能修改用户名、密码、性别信息
     */
    @PostMapping(UPDATE_USER_PATH)
    @Logging(message = UPDATE_USER_PATH)
    @Operation(summary = "根据用户电话更新用户")
    public Result<String> updateUser(
            @RequestBody UserUpdateVO userUpdateVO
    ) {
        String telephone = userUpdateVO.getTelephone();
        UserToUpdateDataVO userToUpdateDataVO = userUpdateVO.getUserToUpdateDataVO();
        if (!StringUtils.hasText(telephone)) {
            throw new IllegalArgumentException("请提供用户手机号码");
        }
        if (userToUpdateDataVO == null)  return Result.success("更新成功");

        UserPO userPO = new UserPO();
        BeanUtils.copyProperties(userToUpdateDataVO, userPO);

        userService.updateUser(telephone, userPO);
        return Result.success("更新成功");
    }

    @GetMapping(DELETE_USER_PATH)
    @Logging(message = DELETE_USER_PATH)
    @Operation(summary = "根据用户手机号删除用户")
    public Result<String> deleteUserByUserTelephone(@RequestParam(value="telephone", required = false) String telephone) {
        if (telephone == null) return Result.error("请指定用户手机号");
        UserPO toDelete = new UserPO();
        toDelete.telephone = telephone;
        userService.deleteUser(toDelete);
        return Result.success("删除用户成功");
    }



}
