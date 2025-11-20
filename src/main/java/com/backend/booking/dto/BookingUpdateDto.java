package com.backend.booking.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class BookingUpdateDto {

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
    
}
