package kr.hs.yakpari.service;

import kr.hs.yakpari.client.DurApiClient;
import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.domain.MedicationStatus;
import kr.hs.yakpari.domain.MyMedication;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.DurApiResponse;
import kr.hs.yakpari.dto.SafetyCheckResponse;
import kr.hs.yakpari.dto.SafetyConflict;
import kr.hs.yakpari.repository.MyMedicationRepository;
import kr.hs.yakpari.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SafetyCheckServiceImpl implements SafetyCheckService {

    private final DurApiClient durApiClient;
    private final MyMedicationRepository myMedicationRepository;
    private final UserRepository userRepository;

    @Override
    public SafetyCheckResponse check(String email, String itemSeq) {
        if (itemSeq == null || itemSeq.isBlank()) {
            throw new BusinessException(ErrorCode.INVALID_INPUT, "itemSeq가 필요합니다.");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Set<String> takingItemSeqs = myMedicationRepository
                .findAllByUserOrderByCreatedAtDesc(user).stream()
                .filter(m -> m.getStatus() == MedicationStatus.TAKING)
                .map(MyMedication::getItemSeq)
                .collect(Collectors.toSet());

        List<SafetyConflict> conflicts = new ArrayList<>();

        for (DurApiResponse.DurItem item : durApiClient.getTabooList(itemSeq)) {
            if (takingItemSeqs.contains(item.getMixtureItemSeq())) {
                conflicts.add(SafetyConflict.builder()
                        .type(SafetyConflict.ConflictType.TABOO)
                        .withItemSeq(item.getMixtureItemSeq())
                        .withItemName(item.getMixtureItemName())
                        .reason(item.getProhibitContent())
                        .build());
            }
        }

        for (DurApiResponse.DurItem item : durApiClient.getDuplicateEffectList(itemSeq)) {
            if (takingItemSeqs.contains(item.getItemSeq())) {
                conflicts.add(SafetyConflict.builder()
                        .type(SafetyConflict.ConflictType.DUPLICATE_EFFECT)
                        .withItemSeq(item.getItemSeq())
                        .withItemName(item.getItemName())
                        .reason(item.getEffectName())
                        .build());
            }
        }

        return SafetyCheckResponse.builder()
                .itemSeq(itemSeq)
                .safe(conflicts.isEmpty())
                .conflicts(conflicts)
                .build();
    }
}
