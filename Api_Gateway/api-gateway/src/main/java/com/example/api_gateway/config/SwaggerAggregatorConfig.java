package com.example.api_gateway.config;

import org.springdoc.core.properties.AbstractSwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import jakarta.annotation.PostConstruct;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
public class SwaggerAggregatorConfig {

    @Autowired
    @Lazy
    private SwaggerUiConfigProperties swaggerUiConfigProperties;

    @Autowired
    private DiscoveryClient discoveryClient;

    @PostConstruct
    public void init() {
        List<String> services = discoveryClient.getServices().stream()
                .filter(service -> !service.equals("api-gateway"))
                .toList();

        Set<AbstractSwaggerUiConfigProperties.SwaggerUrl> swaggerUrls = new HashSet<>();
        
        for (String service : services) {
            AbstractSwaggerUiConfigProperties.SwaggerUrl swaggerUrl = 
                new AbstractSwaggerUiConfigProperties.SwaggerUrl();
            swaggerUrl.setName(service);
            swaggerUrl.setUrl("/" + service.toLowerCase() + "/v3/api-docs");
            swaggerUrls.add(swaggerUrl);
        }

        swaggerUiConfigProperties.setUrls(swaggerUrls);
    }
}