package com.l1akr.fas_user.pojo.vo;

import com.l1akr.fas_common.pojo.po.UserPO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 可更新字段仅有三个，更新手机号码需要验证，以后再写
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema
public class UserToUpdateDataVO {

    /**
     * 用户名
     * 用户登录时使用的用户名
     */
    public String username;

    /**
     * 用户密码
     * 用户登录时使用的密码，建议使用加密存储
     */
    public String password;

    /**
     * 用户性别
     * 用户的性别信息，true表示男性，false表示女性
     */
    public Boolean sex;

}
