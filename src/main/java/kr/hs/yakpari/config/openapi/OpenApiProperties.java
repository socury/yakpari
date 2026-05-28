package kr.hs.yakpari.config.openapi;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "openapi")
public class OpenApiProperties {

    private Endpoint drug = new Endpoint();
    private Endpoint dur = new Endpoint();
    private Endpoint permission = new Endpoint();

    @Getter
    @Setter
    public static class Endpoint {
        private String baseUrl;
        private String serviceKey;
        private int timeoutMs = 5000;
    }
}
