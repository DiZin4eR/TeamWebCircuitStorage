package com.teamweb.domain;

import com.teamweb.domain.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    private ElementModel elementModel;
    private Long amount;
    @ManyToOne(optional = false)
    private Student student;

    private final Instant createdAt = Instant.now();
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private LoanStatus status;

}
