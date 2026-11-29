package kh.edu.istad.platform.persistence.entity;

import jakarta.persistence.*;
import kh.edu.istad.platform.loan.domain.valueobject.LoanStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "loans")
public class LoanEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID memberId;

    @Column(nullable = false)
    private LocalDate borrowedOn;

    @Column(nullable = false)
    private LocalDate dueOn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private LoanStatus status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fine;

    private int extensionCount;

    @Column(length = 2000)
    private String failureMessages;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LoanItemEntity> items = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof LoanEntity that)) return false;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
