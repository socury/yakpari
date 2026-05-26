package kr.hs.yakpari.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class MedicationSearchResponse {
    private String keyword;
    private boolean corrected;
    private String correctedKeyword;
    private int totalCount;
    private int pageNo;
    private int numOfRows;
    private List<MedicationSummary> items;
}
