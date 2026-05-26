package kr.hs.yakpari.dto;

import kr.hs.yakpari.domain.MedicationStatus;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class MyMedicationRequest {
    private String itemSeq;
    private String itemName;
    private MedicationStatus status;
    private LocalDate startDate;
    private String memo;
}
