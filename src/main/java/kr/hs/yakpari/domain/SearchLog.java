package kr.hs.yakpari.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class SearchLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String keyword;

    private Boolean corrected; // 오타 교정 발생 여부

    private String correctedKeyword;

    private LocalDateTime searchedAt;
}
