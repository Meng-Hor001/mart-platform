package kh.edu.istad.platform.persistence.entity;

import jakarta.persistence.*;
import kh.edu.istad.platform.loan.domain.valueobject.BookCondition;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "loan_items")
@IdClass(LoanItemEntityId.class)
public class LoanItemEntity {
    @Id
    private Long id;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id")
    private LoanEntity loan;

    @Column(nullable = false)
    private UUID copyId;

    @Column(nullable = false)
    private UUID bookId;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "book_condition", length = 20)
    private BookCondition condition;

    private String damagePhotoUrl;
}
