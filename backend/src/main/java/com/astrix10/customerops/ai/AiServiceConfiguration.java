package com.astrix10.customerops.ai;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/** Configures the synchronous HTTP client used for internal service calls. */
@Configuration
public class AiServiceConfiguration {
    @Bean RestClient.Builder restClientBuilder() { return RestClient.builder(); }
}
