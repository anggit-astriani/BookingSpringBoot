package com.backend.booking.dto;

import lombok.Data;

@Data
public class BookingConsumptionCreateDto {
    
    private Integer quantity;

    private Integer bookingId;

    private Long consumptionId;

}
