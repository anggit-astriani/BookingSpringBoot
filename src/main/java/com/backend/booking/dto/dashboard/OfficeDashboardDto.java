package com.backend.booking.dto.dashboard;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfficeDashboardDto {
    private Long officeId;
    private String officeName;
    private List<RoomDashboardDto> rooms;
}
