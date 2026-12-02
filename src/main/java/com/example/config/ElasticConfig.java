package com.example.config;

import java.net.URI;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @param baseUrl Elastic base url
 */
@ConfigurationProperties(prefix = "es")
public record ElasticConfig(URI baseUrl) {}
