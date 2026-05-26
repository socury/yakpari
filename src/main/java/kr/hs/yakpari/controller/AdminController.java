package kr.hs.yakpari.controller;

import kr.hs.yakpari.common.response.ApiResponse;
import kr.hs.yakpari.dto.SearchLogResponse;
import kr.hs.yakpari.domain.SearchLog;
import kr.hs.yakpari.repository.SearchLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {

    private final SearchLogRepository searchLogRepository;

    @GetMapping("/search-logs")
    public ApiResponse<Page<SearchLogResponse>> getSearchLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<SearchLogResponse> result = searchLogRepository
                .findAllByOrderBySearchedAtDesc(PageRequest.of(page, size))
                .map(this::toResponse);
        return ApiResponse.success(result);
    }

    private SearchLogResponse toResponse(SearchLog log) {
        return SearchLogResponse.builder()
                .id(log.getId())
                .userEmail(log.getUser() != null ? log.getUser().getEmail() : null)
                .keyword(log.getKeyword())
                .corrected(log.getCorrected())
                .correctedKeyword(log.getCorrectedKeyword())
                .searchedAt(log.getSearchedAt())
                .build();
    }
}
