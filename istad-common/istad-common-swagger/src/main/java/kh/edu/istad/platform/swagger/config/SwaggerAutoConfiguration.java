package kh.edu.istad.platform.swagger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(OpenAPI.class)
@EnableConfigurationProperties({SwaggerProperties.class})
public class SwaggerAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    public OpenAPI openAPI(SwaggerProperties properties,
                           @Value("${spring.application.name:service}") String applicationName) {
        String title = properties.title() != null ? properties.title() : applicationName + " API";
        String version = properties.version() != null ? properties.version() : "1.0.0";

        return new OpenAPI().info(new Info()
                .title(title)
                .description(properties.description())
                .version(version));
    }
}
