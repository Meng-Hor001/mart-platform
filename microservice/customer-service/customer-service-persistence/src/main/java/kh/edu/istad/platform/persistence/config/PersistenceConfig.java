package kh.edu.istad.platform.persistence.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "kh.edu.istad.platform.persistence.repository")
@EntityScan(basePackages = "kh.edu.istad.platform.persistence.entity")
public class PersistenceConfig {
}
