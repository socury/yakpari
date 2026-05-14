package kr.hs.yakpari.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class MyMedication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String itemSeq; // 식약처 품목일련번호

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MedicationStatus status; // TAKING, STOPPED, COMPLETED

    private String itemName;

    private LocalDate startDate;
}
