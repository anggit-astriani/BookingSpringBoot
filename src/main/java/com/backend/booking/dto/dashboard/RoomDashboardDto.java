package com.backend.booking.dto.dashboard;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomDashboardDto {
    private Long BookingId;
    private Long roomId;
    private String roomName;
    private Double usagePercentage;
    private Long totalConsumptionAmount;
    private List<ConsumptionDetailDto> consumptionDetails;
}
