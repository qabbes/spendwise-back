package com.skillprep.spendwise.domain;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name="transactions")
public class Transaction {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Category category;

    @Column(nullable=false, precision=14, scale=2)
    private BigDecimal amount;

    @Column(nullable=false, length=3)
    private String currency; // "EUR", "USD"

    @Column(nullable=false)
    private LocalDate occurredAt;

    private String note;
}
