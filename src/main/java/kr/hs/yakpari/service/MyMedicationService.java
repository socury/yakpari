package kr.hs.yakpari.service;

import kr.hs.yakpari.dto.MyMedicationRequest;
import kr.hs.yakpari.dto.MyMedicationResponse;

import java.util.List;

public interface MyMedicationService {
    MyMedicationResponse add(String email, MyMedicationRequest request);
    List<MyMedicationResponse> findAll(String email);
    MyMedicationResponse update(String email, Long id, MyMedicationRequest request);
    void delete(String email, Long id);
}
