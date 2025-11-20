package com.backend.booking.dto;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingDto {
    
    @NotNull(message = "bookingDate is required")
    private LocalDateTime bookingDate;

    @NotNull(message = "startTime is required")
    private LocalDateTime startTime;

    @NotNull(message = "endTime is required")
    private LocalDateTime endTime;

    @NotNull(message = "participants is required")
    private Integer participants;

    @NotNull(message = "roomId is required")
    private Long roomId;

    private List<BookingConsumptionDto> listConsumptions;

}
