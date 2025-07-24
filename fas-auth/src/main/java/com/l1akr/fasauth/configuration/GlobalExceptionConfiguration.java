package com.l1akr.fasauth.configuration;

import com.l1akr.fas_common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionConfiguration {

    private static final String TAG = "GlobalExceptionConfiguration";

    @ExceptionHandler(Exception.class)
    private Result<String> handler(Exception e) {
        log.error("exception raised as: {}", e.getMessage());
        return Result.error(e.getMessage());
    }

}
