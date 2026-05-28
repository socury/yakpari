package kr.hs.yakpari.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class SafetyCheckResponse {
    private String itemSeq;
    private boolean safe;
    private List<SafetyConflict> conflicts;
}
