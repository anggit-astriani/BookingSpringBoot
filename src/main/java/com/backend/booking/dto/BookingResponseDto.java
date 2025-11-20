package com.backend.booking.dto;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

import lombok.Data;

@Data
public class BookingResponseDto {
    
    private Long id;

    private String officeName;

    private LocalDateTime bookingDate;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer participants;

    private Long roomId;

    private String roomName;

    private LocalDateTime createdAt;

    private List<BookingConsumptionDto> listConsumptions;

}
