package com.backend.booking.dto;

import lombok.Data;

@Data
public class BookingConsumptionResponseDto {
    private long id;

    private Integer quantity;

    private Integer bookingId;

    private String officeName;

    private String roomName;

    private Long consumptionId;

    private String consumptionName;
}
