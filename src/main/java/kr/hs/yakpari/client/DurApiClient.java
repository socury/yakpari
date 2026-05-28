package kr.hs.yakpari.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.config.openapi.OpenApiProperties;
import kr.hs.yakpari.dto.DurApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

@Slf4j
@Component
public class DurApiClient {

    private final RestClient durRestClient;
    private final OpenApiProperties properties;

    public DurApiClient(@Qualifier("durRestClient") RestClient durRestClient,
                        OpenApiProperties properties) {
        this.durRestClient = durRestClient;
        this.properties = properties;
    }

    @CircuitBreaker(name = "durApi", fallbackMethod = "fallback")
    @Retry(name = "durApi")
    public List<DurApiResponse.DurItem> getTabooList(String itemSeq) {
        return call("/getUsjntTabooInfoList03", itemSeq);
    }

    @CircuitBreaker(name = "durApi", fallbackMethod = "fallback")
    @Retry(name = "durApi")
    public List<DurApiResponse.DurItem> getDuplicateEffectList(String itemSeq) {
        return call("/getEfcyDplctInfoList03", itemSeq);
    }

    private List<DurApiResponse.DurItem> fallback(String itemSeq, Throwable t) {
        log.warn("DUR API 호출 실패, 빈 결과 반환 (itemSeq={}): {}", itemSeq, t.getMessage());
        return Collections.emptyList();
    }

    private List<DurApiResponse.DurItem> call(String path, String itemSeq) {
        URI uri = UriComponentsBuilder
                .fromUriString(properties.getDur().getBaseUrl() + path)
                .queryParam("serviceKey", properties.getDur().getServiceKey())
                .queryParam("type", "json")
                .queryParam("itemSeq", itemSeq)
                .queryParam("pageNo", 1)
                .queryParam("numOfRows", 100)
                .build()
                .encode(StandardCharsets.UTF_8)
                .toUri();

        try {
            DurApiResponse response = durRestClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(DurApiResponse.class);

            if (response == null || response.getBody() == null || response.getBody().getItems() == null) {
                return Collections.emptyList();
            }
            return response.getBody().getItems();
        } catch (RestClientException e) {
            log.warn("DUR API 호출 실패: {}", e.getMessage());
            throw new BusinessException(ErrorCode.EXTERNAL_API_ERROR, e.getMessage());
        }
    }
}
