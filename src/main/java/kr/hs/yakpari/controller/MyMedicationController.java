package kr.hs.yakpari.controller;

import kr.hs.yakpari.common.response.ApiResponse;
import kr.hs.yakpari.dto.MyMedicationRequest;
import kr.hs.yakpari.dto.MyMedicationResponse;
import kr.hs.yakpari.dto.SafetyCheckResponse;
import kr.hs.yakpari.service.MyMedicationService;
import kr.hs.yakpari.service.SafetyCheckService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/me/medications")
public class MyMedicationController {

    private final MyMedicationService myMedicationService;
    private final SafetyCheckService safetyCheckService;

    @PostMapping
    public ApiResponse<MyMedicationResponse> add(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody MyMedicationRequest request) {
        return ApiResponse.success(myMedicationService.add(userDetails.getUsername(), request));
    }

    @GetMapping
    public ApiResponse<List<MyMedicationResponse>> findAll(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ApiResponse.success(myMedicationService.findAll(userDetails.getUsername()));
    }

    @PutMapping("/{id}")
    public ApiResponse<MyMedicationResponse> update(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @RequestBody MyMedicationRequest request) {
        return ApiResponse.success(myMedicationService.update(userDetails.getUsername(), id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id) {
        myMedicationService.delete(userDetails.getUsername(), id);
        return ApiResponse.success();
    }

    @GetMapping("/safety-check")
    public ApiResponse<SafetyCheckResponse> safetyCheck(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam("itemSeq") String itemSeq) {
        return ApiResponse.success(safetyCheckService.check(userDetails.getUsername(), itemSeq));
    }
}
