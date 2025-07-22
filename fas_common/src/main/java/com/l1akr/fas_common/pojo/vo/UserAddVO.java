package com.l1akr.fas_common.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAddVO {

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
    public Boolean sex = false; // 默认女

    /**
     * 用户电话号码
     * 用户的联系电话
     */
    public String telephone;

    /**
     * 是否可删除
     */
    public Boolean deletable = true;

}
