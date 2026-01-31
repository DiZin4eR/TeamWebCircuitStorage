package com.teamweb.web.dto;

import com.teamweb.domain.enums.ElementCategory;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ElementModelDTO {

    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;
    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotNull(message = "Category cannot be empty")
    private ElementCategory category;

    @NotNull(message = "Total amount cannot be empty")
    @Digits(integer = 10, fraction = 0, message = "Total amount must be a positive integer")
    private String totalAmount;
    private String loaned;
    private String available;

    @NotBlank(message = "Datasheet URL cannot be empty")
    private String datasheetUrl;
    @NotBlank(message = "Image URL cannot be empty")
    private String imageUrl;

}
