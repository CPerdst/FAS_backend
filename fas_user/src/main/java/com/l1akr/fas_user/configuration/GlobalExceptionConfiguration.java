package com.l1akr.fas_user.configuration;

import com.l1akr.fas_common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionConfiguration {

    public static final String TAG = "GlobalExceptionConfiguration";

    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception ex){
        log.error("{} exception for: {}", TAG, ex.getMessage());
        return Result.error(ex.getMessage());
    }

}
