package kh.edu.istad.platform.swagger.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "istad.swagger")
public record SwaggerProperties(
        String title,
        String description,
        String version
){
}
