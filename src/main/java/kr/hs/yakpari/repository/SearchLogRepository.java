package kr.hs.yakpari.repository;

import kr.hs.yakpari.domain.SearchLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SearchLogRepository extends JpaRepository<SearchLog, Long> {
    Page<SearchLog> findAllByOrderBySearchedAtDesc(Pageable pageable);
}
