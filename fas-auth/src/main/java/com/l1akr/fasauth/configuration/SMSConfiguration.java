package com.l1akr.fasauth.configuration;

import com.l1akr.fas_common.util.SMSProvider;
import com.l1akr.fasauth.properties.AuthProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class SMSConfiguration {

    private final AuthProperties authProperties;

    public SMSConfiguration(AuthProperties authProperties) {
        this.authProperties = authProperties;
    }

    @Bean
    public SMSProvider smsProvider() {
        log.info("smsProvider instantiated");
        return new SMSProvider(authProperties.getAlibabaAccessKeyId(), authProperties.getAlibabaAccessKeySecret());
    }

}
