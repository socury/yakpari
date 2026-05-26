package kr.hs.yakpari.service;

import kr.hs.yakpari.dto.MedicationDetail;
import kr.hs.yakpari.dto.MedicationSearchResponse;

public interface MedicationService {
    MedicationSearchResponse search(String keyword, int pageNo, int numOfRows);

    MedicationDetail getDetail(String itemSeq);
}
