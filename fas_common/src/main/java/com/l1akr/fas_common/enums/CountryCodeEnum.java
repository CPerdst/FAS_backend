package com.l1akr.fas_common.enums;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

// 号码国家编码
@Getter
public enum CountryCodeEnum {

    CN(86);

    final Integer code;

    CountryCodeEnum(Integer code) {
        this.code = code;
    }
}