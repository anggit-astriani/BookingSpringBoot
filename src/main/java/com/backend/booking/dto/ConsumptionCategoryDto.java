package com.backend.booking.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ConsumptionCategoryDto {
    
    private Long id;

    @NotEmpty(message = "name is required")
    private String name;

    @NotNull(message = "Price is required")
    private Integer maxPrice;

    private LocalDateTime createdAt;
}
