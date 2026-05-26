package kr.hs.yakpari.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "search_log")
public class SearchLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String keyword;

    @Column(nullable = false)
    private Boolean corrected;

    private String correctedKeyword;

    @Column(nullable = false)
    private LocalDateTime searchedAt;

    @Builder
    public SearchLog(User user, String keyword, Boolean corrected, String correctedKeyword) {
        this.user = user;
        this.keyword = keyword;
        this.corrected = corrected;
        this.correctedKeyword = correctedKeyword;
        this.searchedAt = LocalDateTime.now();
    }
}
