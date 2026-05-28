package kr.hs.yakpari.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.config.openapi.OpenApiProperties;
import kr.hs.yakpari.dto.PermissionApiResponse;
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
public class PermissionApiClient {

    private final RestClient permissionRestClient;
    private final OpenApiProperties properties;

    public PermissionApiClient(@Qualifier("permissionRestClient") RestClient permissionRestClient,
                               OpenApiProperties properties) {
        this.permissionRestClient = permissionRestClient;
        this.properties = properties;
    }

    @CircuitBreaker(name = "permissionApi", fallbackMethod = "itemSeqFallback")
    @Retry(name = "permissionApi")
    public PermissionApiResponse.PermissionItem findByItemSeq(String itemSeq) {
        List<PermissionApiResponse.PermissionItem> items = call(builder -> builder.queryParam("item_seq", itemSeq));
        return items.isEmpty() ? null : items.get(0);
    }

    @CircuitBreaker(name = "permissionApi", fallbackMethod = "ingredientFallback")
    @Retry(name = "permissionApi")
    public List<PermissionApiResponse.PermissionItem> findByIngredient(String mainIngredient, int numOfRows) {
        return call(builder -> builder
                .queryParam("main_ingr", mainIngredient)
                .queryParam("numOfRows", numOfRows));
    }

    private PermissionApiResponse.PermissionItem itemSeqFallback(String itemSeq, Throwable t) {
        log.warn("허가정보 API 호출 실패 (itemSeq={}): {}", itemSeq, t.getMessage());
        return null;
    }

    private List<PermissionApiResponse.PermissionItem> ingredientFallback(String mainIngredient, int numOfRows, Throwable t) {
        log.warn("허가정보 API 호출 실패 (ingredient={}): {}", mainIngredient, t.getMessage());
        return Collections.emptyList();
    }

    private List<PermissionApiResponse.PermissionItem> call(java.util.function.Consumer<UriComponentsBuilder> custom) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromUriString(properties.getPermission().getBaseUrl() + "/getDrugPrdtPrmsnDtlInq05")
                .queryParam("serviceKey", properties.getPermission().getServiceKey())
                .queryParam("type", "json")
                .queryParam("pageNo", 1)
                .queryParam("numOfRows", 20);
        custom.accept(builder);

        URI uri = builder.build().encode(StandardCharsets.UTF_8).toUri();

        try {
            PermissionApiResponse response = permissionRestClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(PermissionApiResponse.class);

            if (response == null || response.getBody() == null || response.getBody().getItems() == null) {
                return Collections.emptyList();
            }
            return response.getBody().getItems();
        } catch (RestClientException e) {
            log.warn("의약품 허가정보 API 호출 실패: {}", e.getMessage());
            throw new BusinessException(ErrorCode.EXTERNAL_API_ERROR, e.getMessage());
        }
    }
}
