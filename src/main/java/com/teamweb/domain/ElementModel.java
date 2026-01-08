package com.teamweb.domain;

import com.teamweb.domain.enums.ElementCategory;
import com.teamweb.domain.enums.PinName;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElementModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Model cannot be empty")
    @Column(unique = true, nullable = false)
    private String model;
    @NotBlank(message = "Name cannot be empty")
    @Column(nullable = false)
    private String name;
    @NotNull(message = "Category cannot be empty")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ElementCategory category;
    @NotEmpty(message = "At least one pin must be selected")
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<PinName> pins;
    private String description;
    @Pattern(
            regexp = "^(https?://).+",
            message = "Datasheet URL must start with http:// or https://"
    )
    private String datasheetUrl;
    private Instant createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = Instant.now();
    }

}
