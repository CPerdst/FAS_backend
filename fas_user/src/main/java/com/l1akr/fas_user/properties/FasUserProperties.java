package com.l1akr.fas_user.properties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "config")
@Component
@RefreshScope
@AllArgsConstructor
@NoArgsConstructor
@Data
public class FasUserProperties {

    

}
