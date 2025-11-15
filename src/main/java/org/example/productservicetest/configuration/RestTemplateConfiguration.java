package org.example.productservicetest.configuration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class RestTemplateConfiguration {
    @Bean

    public RestTemplate getLoadBalancedRestTemplate(){
        return new RestTemplate();
    }
@Bean
    public RestTemplate getRestTemplate(){
        return new RestTemplate();
    }
}
