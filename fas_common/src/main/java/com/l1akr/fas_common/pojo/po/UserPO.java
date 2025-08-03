package com.l1akr.fas_common.pojo.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("user_base")
public class UserPO {

    /**
     * 用户ID
     * 唯一标识每个用户的主键
     */
    @TableId(type = IdType.AUTO)
    public Integer id;

    /**
     * 雪花ID
     */
    @TableField
    public Long snowId;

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
     * 用户真正姓名
     */
    public String name;

    /**
     * 用户性别
     * 用户的性别信息，true表示男性，false表示女性
     */
    public Boolean sex;

    /**
     * 用户头像URL
     * 用户头像的图片地址
     */
    public String avatar;

    /**
     * 是否可删除
     */
    public Boolean deletable;

    /**
     * 用户电话号码
     * 用户的联系电话
     */
    public String telephone;

    /**
     * 创建时间
     * 记录用户信息首次创建的时间
     */
    public LocalDateTime createTime;

    /**
     * 更新时间
     * 记录用户信息最后更新的时间
     */
    public LocalDateTime updateTime;

    /**
     * 初始化创建时间和更新时间
     * 该方法用于在创建用户信息时初始化创建时间和更新时间为当前时间
     */
    public void initTime() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }

}