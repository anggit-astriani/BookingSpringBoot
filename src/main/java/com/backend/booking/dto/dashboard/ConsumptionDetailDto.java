package com.backend.booking.dto.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsumptionDetailDto {
    private String categoryName;
    private Integer totalQuantity;
}
