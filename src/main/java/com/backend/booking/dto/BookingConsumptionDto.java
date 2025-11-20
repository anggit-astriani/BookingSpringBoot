package com.backend.booking.dto;

import lombok.Data;

@Data
public class BookingConsumptionDto {
    
    private Integer quantity;

    private Integer bookingId;

    private Long consumptionId;

    private String name;
    
}
