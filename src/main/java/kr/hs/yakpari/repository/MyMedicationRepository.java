package kr.hs.yakpari.repository;

import kr.hs.yakpari.domain.MyMedication;
import kr.hs.yakpari.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MyMedicationRepository extends JpaRepository<MyMedication, Long> {
    List<MyMedication> findAllByUserOrderByCreatedAtDesc(User user);
    boolean existsByUserAndItemSeq(User user, String itemSeq);
}
