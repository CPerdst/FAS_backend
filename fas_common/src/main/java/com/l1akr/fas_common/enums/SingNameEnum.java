package com.l1akr.fas_common.enums;

import lombok.Getter;

// 签名名称
@Getter
public enum SingNameEnum {

    QUICK_VERIFY_PLATFORM("速通互联验证平台"),

    QUICK_VERIFY_SERVICE("速通互联验证服务"),

    QUICK_VERIFY_CODE("速通互联验证码");

    final String content;

    SingNameEnum(String content) {
        this.content = content;
    }

}
