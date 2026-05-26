package kr.hs.yakpari.dto;

import kr.hs.yakpari.domain.MedicationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
public class MyMedicationResponse {
    private Long id;
    private String itemSeq;
    private String itemName;
    private MedicationStatus status;
    private LocalDate startDate;
    private String memo;
    private LocalDateTime createdAt;
}
