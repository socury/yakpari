package kr.hs.yakpari.config.openapi;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.ClientHttpRequestFactorySettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class OpenApiClientConfig {

    private final OpenApiProperties properties;

    public OpenApiClientConfig(OpenApiProperties properties) {
        this.properties = properties;
    }

    @Bean
    @Qualifier("drugRestClient")
    public RestClient drugRestClient() {
        return buildClient(properties.getDrug());
    }

    @Bean
    @Qualifier("durRestClient")
    public RestClient durRestClient() {
        return buildClient(properties.getDur());
    }

    @Bean
    @Qualifier("permissionRestClient")
    public RestClient permissionRestClient() {
        return buildClient(properties.getPermission());
    }

    private RestClient buildClient(OpenApiProperties.Endpoint endpoint) {
        ClientHttpRequestFactorySettings settings = ClientHttpRequestFactorySettings.defaults()
                .withConnectTimeout(Duration.ofMillis(endpoint.getTimeoutMs()))
                .withReadTimeout(Duration.ofMillis(endpoint.getTimeoutMs()));
        ClientHttpRequestFactory factory = ClientHttpRequestFactoryBuilder.detect().build(settings);
        return RestClient.builder()
                .baseUrl(endpoint.getBaseUrl())
                .defaultHeader("Accept", MediaType.APPLICATION_JSON_VALUE)
                .requestFactory(factory)
                .build();
    }
}
