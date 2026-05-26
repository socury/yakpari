package kr.hs.yakpari.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class MedicationSummary {
    private String itemSeq;
    private String itemName;
    private String entpName;
    private String efficacy;
    private String itemImage;
}
