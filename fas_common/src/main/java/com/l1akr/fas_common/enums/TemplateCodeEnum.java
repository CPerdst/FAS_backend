package com.l1akr.fas_common.enums;

import lombok.Getter;

@Getter
public enum TemplateCodeEnum {
    LOGIN_OR_REGISTER("登录/注册模板", "100001", "您的验证码为${code}。尊敬的客户，以上验证码${min}分钟内有效，请注意保密，切勿告知他人。"),
    REBIND_PHONE("修改绑定手机号模板", "100002", "尊敬的客户，您正在进行修改手机号操作，您的验证码为${code}。以上验证码${min}分钟内有效，请注意保密，切勿告知他人。"),
    RESET_PASSWORD("重置密码模板", "100003", "尊敬的客户，您正在进行重置密码操作，您的验证码为${code}。以上验证码${min}分钟内有效，请注意保密，切勿告知他人。"),
    BIND_NEW_PHONE("绑定新手机号模板", "100004", "尊敬的客户，您正在进行绑定手机号操作，您的验证码为${code}。以上验证码${min}分钟内有效，请注意保密，切勿告知他人。"),
    VERIFY_BIND_PHONE("验证绑定手机号模板", "100005", "尊敬的客户，您正在验证绑定手机号操作，您的验证码为${code}。以上验证码${min}分钟内有效，请注意保密，切勿告知他人。");


    final String templateName;

    final String templateCode;

    final String templateDesc;

    TemplateCodeEnum(String templateName, String templateCode, String templateDesc) {
        this.templateName = templateName;
        this.templateCode = templateCode;
        this.templateDesc = templateDesc;
    }

}
