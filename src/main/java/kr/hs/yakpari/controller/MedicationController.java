package kr.hs.yakpari.controller;

import kr.hs.yakpari.common.response.ApiResponse;
import kr.hs.yakpari.dto.AlternativesResponse;
import kr.hs.yakpari.dto.MedicationDetail;
import kr.hs.yakpari.dto.MedicationSearchResponse;
import kr.hs.yakpari.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/medications")
public class MedicationController {

    private final MedicationService medicationService;

    @GetMapping
    public ApiResponse<MedicationSearchResponse> search(
            @RequestParam("keyword") String keyword,
            @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
            @RequestParam(value = "numOfRows", defaultValue = "10") int numOfRows
    ) {
        return ApiResponse.success(medicationService.search(keyword, pageNo, numOfRows));
    }

    @GetMapping("/{itemSeq}")
    public ApiResponse<MedicationDetail> getDetail(@PathVariable("itemSeq") String itemSeq) {
        return ApiResponse.success(medicationService.getDetail(itemSeq));
    }

    @GetMapping("/{itemSeq}/alternatives")
    public ApiResponse<AlternativesResponse> getAlternatives(@PathVariable("itemSeq") String itemSeq) {
        return ApiResponse.success(medicationService.findAlternatives(itemSeq));
    }
}
