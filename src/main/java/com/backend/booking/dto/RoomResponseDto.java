package com.backend.booking.dto;

import lombok.Data;

@Data
public class RoomResponseDto {

    private Long id;

    private String name;

    private Integer capacity;

    private Long officeId;

    private String officeName;
    
}
