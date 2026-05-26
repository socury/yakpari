package kr.hs.yakpari.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class MedicationDetail {
    private String itemSeq;
    private String itemName;
    private String entpName;
    private String efficacy;
    private String useMethod;
    private String warning;
    private String caution;
    private String interaction;
    private String sideEffect;
    private String storage;
    private String itemImage;
    private String openDate;
    private String updateDate;
}
