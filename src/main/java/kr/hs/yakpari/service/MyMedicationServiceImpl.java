package kr.hs.yakpari.service;

import kr.hs.yakpari.common.exception.BusinessException;
import kr.hs.yakpari.common.exception.ErrorCode;
import kr.hs.yakpari.domain.MedicationStatus;
import kr.hs.yakpari.domain.MyMedication;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.MyMedicationRequest;
import kr.hs.yakpari.dto.MyMedicationResponse;
import kr.hs.yakpari.repository.MyMedicationRepository;
import kr.hs.yakpari.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MyMedicationServiceImpl implements MyMedicationService {

    private final MyMedicationRepository myMedicationRepository;
    private final UserRepository userRepository;

    @Override
    public MyMedicationResponse add(String email, MyMedicationRequest request) {
        User user = findUser(email);

        if (myMedicationRepository.existsByUserAndItemSeq(user, request.getItemSeq())) {
            throw new BusinessException(ErrorCode.DUPLICATE_MEDICATION);
        }

        MyMedication myMedication = MyMedication.builder()
                .user(user)
                .itemSeq(request.getItemSeq())
                .itemName(request.getItemName())
                .status(request.getStatus() != null ? request.getStatus() : MedicationStatus.TAKING)
                .startDate(request.getStartDate())
                .memo(request.getMemo())
                .build();

        return toResponse(myMedicationRepository.save(myMedication));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MyMedicationResponse> findAll(String email) {
        User user = findUser(email);
        return myMedicationRepository.findAllByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public MyMedicationResponse update(String email, Long id, MyMedicationRequest request) {
        MyMedication myMedication = findMedication(id, email);
        myMedication.update(request.getStatus(), request.getStartDate(), request.getMemo());
        return toResponse(myMedication);
    }

    @Override
    public void delete(String email, Long id) {
        MyMedication myMedication = findMedication(id, email);
        myMedicationRepository.delete(myMedication);
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
    }

    private MyMedication findMedication(Long id, String email) {
        MyMedication myMedication = myMedicationRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.MY_MEDICATION_NOT_FOUND));
        if (!myMedication.getUser().getEmail().equals(email)) {
            throw new BusinessException(ErrorCode.FORBIDDEN);
        }
        return myMedication;
    }

    private MyMedicationResponse toResponse(MyMedication m) {
        return MyMedicationResponse.builder()
                .id(m.getId())
                .itemSeq(m.getItemSeq())
                .itemName(m.getItemName())
                .status(m.getStatus())
                .startDate(m.getStartDate())
                .memo(m.getMemo())
                .createdAt(m.getCreatedAt())
                .build();
    }
}
