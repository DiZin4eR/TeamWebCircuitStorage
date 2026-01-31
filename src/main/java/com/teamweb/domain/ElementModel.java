package com.teamweb.domain;

import com.teamweb.domain.enums.ElementCategory;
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
public class ElementModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String model;
    @Column(unique = true, nullable = false)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ElementCategory category;

    private String datasheetUrl;
    private String imageUrl;

    @Column(nullable = false)
    private Long totalAmount;
    @Column(nullable = false)
    private Long loaned;
    @Column(nullable = false)
    private Long available;

    private Instant createdAt;

    public void refreshAvailability() {
        available = totalAmount - loaned;
    }


    @PrePersist
    public void onCreate() {
        available = totalAmount;
        loaned = 0L;
        createdAt = Instant.now();
    }

    @PreUpdate
    public void onUpdate() {
        refreshAvailability();
    }
}
