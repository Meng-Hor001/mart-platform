package kh.edu.istad.platform.business.persistence.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

@Configuration
@EnableReactiveMongoRepositories(basePackages = "kh.edu.istad.platform.business.persistence.repository")
public class PersistenceConfig {
}
