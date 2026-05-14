package kr.hs.yakpari.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class RefreshToken extends BaseEntity{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String token;

    private LocalDateTime expiresAt;
}
