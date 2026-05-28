package kr.hs.yakpari.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SafetyConflict {
    private ConflictType type;
    private String withItemSeq;
    private String withItemName;
    private String reason;

    public enum ConflictType {
        TABOO,
        DUPLICATE_EFFECT
    }
}
