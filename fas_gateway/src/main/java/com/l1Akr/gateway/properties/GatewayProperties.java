package com.l1Akr.gateway.properties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@RefreshScope
@Component("MyGatewayProperties")
@ConfigurationProperties(prefix = "metadata")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class GatewayProperties {

    private String version;
    private String healthBeat;

}
