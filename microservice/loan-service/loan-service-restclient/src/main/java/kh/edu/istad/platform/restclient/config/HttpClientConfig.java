package kh.edu.istad.platform.restclient.config;

import kh.edu.istad.platform.restclient.client.CatalogClient;
import kh.edu.istad.platform.restclient.client.MemberClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "member", types = MemberClient.class)
@ImportHttpServices(group = "catalog", types = CatalogClient.class)
public class HttpClientConfig {
}
