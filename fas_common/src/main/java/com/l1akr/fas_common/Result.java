package com.l1akr.fas_common;

import com.l1akr.fas_common.enums.ResultEnum;
import lombok.Data;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;


@Data
public class Result<T> {

    // 操作代码
    Integer code;

    // 提示信息
    String message;

    // 结果数据
    T data;

    public Result(@NotNull ResultEnum resultCode) {
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public Result(@NotNull ResultEnum resultCode, T data) {
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
        this.data = data;
    }

    public Result(String message) {
        this.message = message;
    }

    //成功返回封装-无数据
    public static @NotNull Result<String> success() {
        return new Result<>(ResultEnum.SUCCESS);
    }

    //成功返回封装-带数据
    public static <T> @NotNull Result<T> success(T data) {
        return new Result<>(ResultEnum.SUCCESS, data);
    }

    //失败返回封装-使用默认提示信息
    public static @NotNull Result<String> error() {
        return new Result<>(ResultEnum.FAILED);
    }

    //失败返回封装-使用自定义提示信息
    public static @NotNull Result<String> error(String message) {
        return new Result<>(ResultEnum.FAILED, message);
    }

}
