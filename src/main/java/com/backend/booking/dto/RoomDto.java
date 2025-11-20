package com.backend.booking.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoomDto {
    
    @NotEmpty(message = "Name is required")
    private String name;

    @NotNull(message = "Capacity is required")
    private Integer capacity;

    @NotNull(message = "Office ID is required")
    private Long officeId;
}
