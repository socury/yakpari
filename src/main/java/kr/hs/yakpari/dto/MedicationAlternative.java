package kr.hs.yakpari.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MedicationAlternative {
    private String itemSeq;
    private String itemName;
    private String entpName;
    private String mainIngredient;
}
