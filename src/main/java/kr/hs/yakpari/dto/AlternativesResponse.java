package kr.hs.yakpari.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class AlternativesResponse {
    private String itemSeq;
    private String itemName;
    private String mainIngredient;
    private List<MedicationAlternative> alternatives;
}
