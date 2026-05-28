package kr.hs.yakpari.service;

import kr.hs.yakpari.client.DrugApiClient;
import kr.hs.yakpari.client.PermissionApiClient;
import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.domain.SearchLog;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.AlternativesResponse;
import kr.hs.yakpari.dto.DrugApiResponse;
import kr.hs.yakpari.dto.MedicationAlternative;
import kr.hs.yakpari.dto.MedicationDetail;
import kr.hs.yakpari.dto.MedicationSearchResponse;
import kr.hs.yakpari.dto.MedicationSummary;
import kr.hs.yakpari.dto.PermissionApiResponse;
import kr.hs.yakpari.repository.SearchLogRepository;
import kr.hs.yakpari.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {

    private final DrugApiClient drugApiClient;
    private final PermissionApiClient permissionApiClient;
    private final SearchLogRepository searchLogRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public MedicationSearchResponse search(String keyword, int pageNo, int numOfRows) {
        if (keyword == null || keyword.isBlank()) {
            throw new BusinessException(ErrorCode.INVALID_INPUT, "검색어를 입력해주세요.");
        }

        DrugApiResponse response = drugApiClient.searchByName(keyword.trim(), pageNo, numOfRows);
        DrugApiResponse.Body body = response.getBody();

        List<MedicationSummary> items = body == null || body.getItems() == null
                ? Collections.emptyList()
                : body.getItems().stream()
                .map(this::toSummary)
                .toList();

        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName()))
                    ? userRepository.findByEmail(auth.getName()).orElse(null)
                    : null;
            searchLogRepository.save(SearchLog.builder()
                    .user(user)
                    .keyword(keyword)
                    .corrected(false)
                    .correctedKeyword(null)
                    .build());
        } catch (Exception e) {
            log.warn("검색 로그 저장 실패: {}", e.getMessage());
        }

        return MedicationSearchResponse.builder()
                .keyword(keyword)
                .corrected(false)
                .correctedKeyword(null)
                .totalCount(body == null || body.getTotalCount() == null ? 0 : body.getTotalCount())
                .pageNo(body == null || body.getPageNo() == null ? pageNo : body.getPageNo())
                .numOfRows(body == null || body.getNumOfRows() == null ? numOfRows : body.getNumOfRows())
                .items(items)
                .build();
    }

    @Override
    public MedicationDetail getDetail(String itemSeq) {
        if (itemSeq == null || itemSeq.isBlank()) {
            throw new BusinessException(ErrorCode.INVALID_INPUT, "itemSeq가 필요합니다.");
        }

        DrugApiResponse response = drugApiClient.findByItemSeq(itemSeq);
        DrugApiResponse.Body body = response.getBody();

        if (body == null || body.getItems() == null || body.getItems().isEmpty()) {
            throw new BusinessException(ErrorCode.MEDICATION_NOT_FOUND);
        }

        return toDetail(body.getItems().get(0));
    }

    @Override
    public AlternativesResponse findAlternatives(String itemSeq) {
        if (itemSeq == null || itemSeq.isBlank()) {
            throw new BusinessException(ErrorCode.INVALID_INPUT, "itemSeq가 필요합니다.");
        }

        PermissionApiResponse.PermissionItem origin = permissionApiClient.findByItemSeq(itemSeq);
        if (origin == null) {
            throw new BusinessException(ErrorCode.MEDICATION_NOT_FOUND);
        }

        String ingredient = origin.getMainIngredient();
        if (ingredient == null || ingredient.isBlank()) {
            ingredient = origin.getMainIngredientEng();
        }

        List<MedicationAlternative> alternatives = ingredient == null || ingredient.isBlank()
                ? List.of()
                : permissionApiClient.findByIngredient(ingredient, 20).stream()
                .filter(item -> !itemSeq.equals(item.getItemSeq()))
                .map(item -> MedicationAlternative.builder()
                        .itemSeq(item.getItemSeq())
                        .itemName(item.getItemName())
                        .entpName(item.getEntpName())
                        .mainIngredient(item.getMainIngredient())
                        .build())
                .toList();

        return AlternativesResponse.builder()
                .itemSeq(origin.getItemSeq())
                .itemName(origin.getItemName())
                .mainIngredient(ingredient)
                .alternatives(alternatives)
                .build();
    }

    private MedicationSummary toSummary(DrugApiResponse.DrugItem item) {
        return MedicationSummary.builder()
                .itemSeq(item.getItemSeq())
                .itemName(item.getItemName())
                .entpName(item.getEntpName())
                .efficacy(item.getEfcyQesitm())
                .itemImage(item.getItemImage())
                .build();
    }

    private MedicationDetail toDetail(DrugApiResponse.DrugItem item) {
        return MedicationDetail.builder()
                .itemSeq(item.getItemSeq())
                .itemName(item.getItemName())
                .entpName(item.getEntpName())
                .efficacy(item.getEfcyQesitm())
                .useMethod(item.getUseMethodQesitm())
                .warning(item.getAtpnWarnQesitm())
                .caution(item.getAtpnQesitm())
                .interaction(item.getIntrcQesitm())
                .sideEffect(item.getSeQesitm())
                .storage(item.getDepositMethodQesitm())
                .itemImage(item.getItemImage())
                .openDate(item.getOpenDe())
                .updateDate(item.getUpdateDe())
                .build();
    }
}
