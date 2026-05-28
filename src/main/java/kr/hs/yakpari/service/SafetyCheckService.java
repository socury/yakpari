package kr.hs.yakpari.service;

import kr.hs.yakpari.dto.SafetyCheckResponse;

public interface SafetyCheckService {
    SafetyCheckResponse check(String email, String itemSeq);
}
