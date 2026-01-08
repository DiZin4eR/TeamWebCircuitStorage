package com.teamweb.domain;

import com.teamweb.domain.enums.Condition;
import com.teamweb.domain.enums.UnitStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.Instant;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Unit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(nullable = false)
    private ElementModel elementModel;
    @Column(name = "inventory_tag")
    private String inventoryTag;
    @Column(name = "serial_number")
    private String serialNumber;
    @NotNull(message = "Condition cannot be empty")
    @Column(name = "unit_condition", nullable = false)
    private Condition condition;
    @NotNull(message = "Status cannot be empty")
    @Column(name = "unit_status", nullable = false)
    private UnitStatus status;
    private String notes;
    private Instant createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = Instant.now();
    }
}
