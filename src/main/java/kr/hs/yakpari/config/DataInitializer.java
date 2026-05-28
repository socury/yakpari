package kr.hs.yakpari.config;

import kr.hs.yakpari.domain.MedicationStatus;
import kr.hs.yakpari.domain.MyMedication;
import kr.hs.yakpari.domain.SearchLog;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.domain.UserRole;
import kr.hs.yakpari.repository.MyMedicationRepository;
import kr.hs.yakpari.repository.SearchLogRepository;
import kr.hs.yakpari.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MyMedicationRepository myMedicationRepository;
    private final SearchLogRepository searchLogRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        userRepository.save(User.builder()
                .email("admin@test.com")
                .password(passwordEncoder.encode("admin1234"))
                .role(UserRole.ADMIN)
                .build());

        User user = userRepository.save(User.builder()
                .email("user@test.com")
                .password(passwordEncoder.encode("user1234"))
                .role(UserRole.USER)
                .build());

        myMedicationRepository.save(MyMedication.builder()
                .user(user)
                .itemSeq("200000143")
                .itemName("타이레놀정500밀리그람")
                .status(MedicationStatus.TAKING)
                .startDate(LocalDate.of(2026, 5, 1))
                .memo("두통 있을 때 복용")
                .build());

        myMedicationRepository.save(MyMedication.builder()
                .user(user)
                .itemSeq("197000037")
                .itemName("게보린정")
                .status(MedicationStatus.STOPPED)
                .startDate(LocalDate.of(2026, 4, 10))
                .build());

        searchLogRepository.save(SearchLog.builder()
                .user(user)
                .keyword("타이레놀")
                .corrected(false)
                .build());

        searchLogRepository.save(SearchLog.builder()
                .user(user)
                .keyword("타이래놀")
                .corrected(true)
                .correctedKeyword("타이레놀")
                .build());

        searchLogRepository.save(SearchLog.builder()
                .keyword("게보린")
                .corrected(false)
                .build());
    }
}
