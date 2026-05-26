package kr.hs.yakpari.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "my_medication")
public class MyMedication extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String itemSeq;

    @Column(nullable = false)
    private String itemName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MedicationStatus status;

    private LocalDate startDate;

    @Column(length = 500)
    private String memo;

    @Builder
    public MyMedication(User user, String itemSeq, String itemName, MedicationStatus status, LocalDate startDate, String memo) {
        this.user = user;
        this.itemSeq = itemSeq;
        this.itemName = itemName;
        this.status = status;
        this.startDate = startDate;
        this.memo = memo;
    }

    public void update(MedicationStatus status, LocalDate startDate, String memo) {
        this.status = status;
        this.startDate = startDate;
        this.memo = memo;
    }
}
