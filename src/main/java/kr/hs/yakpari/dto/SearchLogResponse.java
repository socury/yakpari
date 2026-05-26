package kr.hs.yakpari.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class SearchLogResponse {
    private Long id;
    private String userEmail;
    private String keyword;
    private Boolean corrected;
    private String correctedKeyword;
    private LocalDateTime searchedAt;
}
