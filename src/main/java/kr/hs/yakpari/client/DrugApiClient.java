package kr.hs.yakpari.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.config.openapi.OpenApiProperties;
import kr.hs.yakpari.dto.DrugApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class DrugApiClient {

    private final RestClient drugRestClient;
    private final OpenApiProperties properties;

    public DrugApiClient(@Qualifier("drugRestClient") RestClient drugRestClient,
                         OpenApiProperties properties) {
        this.drugRestClient = drugRestClient;
        this.properties = properties;
    }

    @CircuitBreaker(name = "drugApi", fallbackMethod = "searchFallback")
    @Retry(name = "drugApi")
    public DrugApiResponse searchByName(String itemName, int pageNo, int numOfRows) {
        return call(uri("/getDrbEasyDrugList", itemName, null, pageNo, numOfRows));
    }

    @CircuitBreaker(name = "drugApi", fallbackMethod = "detailFallback")
    @Retry(name = "drugApi")
    public DrugApiResponse findByItemSeq(String itemSeq) {
        return call(uri("/getDrbEasyDrugList", null, itemSeq, 1, 1));
    }

    private DrugApiResponse searchFallback(String itemName, int pageNo, int numOfRows, Throwable t) {
        log.warn("e약은요 API 검색 실패, 빈 결과 반환: {}", t.getMessage());

        DrugApiResponse response = new DrugApiResponse();
        DrugApiResponse.Body body = new DrugApiResponse.Body();
        body.setPageNo(pageNo);
        body.setNumOfRows(numOfRows);
        body.setTotalCount(0);
        body.setItems(java.util.Collections.emptyList());
        response.setBody(body);
        return response;
    }

    private DrugApiResponse detailFallback(String itemSeq, Throwable t) {
        log.warn("e약은요 API 상세 조회 실패: {}", t.getMessage());
        throw new BusinessException(ErrorCode.EXTERNAL_API_ERROR, "약품 정보를 불러올 수 없습니다.");
    }

    private DrugApiResponse call(URI uri) {
        try {
            DrugApiResponse response = drugRestClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(DrugApiResponse.class);
            if (response == null) {
                throw new BusinessException(ErrorCode.EXTERNAL_API_ERROR, "약품 API 응답이 비어있습니다.");
            }
            return response;
        } catch (RestClientException e) {
            log.warn("식약처 API 호출 실패: {}", e.getMessage());
            throw new BusinessException(ErrorCode.EXTERNAL_API_ERROR, e.getMessage());
        }
    }

    private URI uri(String path, String itemName, String itemSeq, int pageNo, int numOfRows) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromUriString(properties.getDrug().getBaseUrl() + path)
                .queryParam("serviceKey", properties.getDrug().getServiceKey())
                .queryParam("type", "json")
                .queryParam("pageNo", pageNo)
                .queryParam("numOfRows", numOfRows);
        if (itemName != null && !itemName.isBlank()) {
            builder.queryParam("itemName", itemName);
        }
        if (itemSeq != null && !itemSeq.isBlank()) {
            builder.queryParam("itemSeq", itemSeq);
        }
        return builder.build().encode(StandardCharsets.UTF_8).toUri();
    }
}
