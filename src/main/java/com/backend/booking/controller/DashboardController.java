package com.backend.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.booking.dto.ResponseData;
import com.backend.booking.dto.dashboard.DashboardResponseDto;
import com.backend.booking.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    
    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<ResponseData<?>> getDashboard(
        @RequestParam(name = "month") int month,
        @RequestParam(name = "year") int year){
            
        if (month < 1 || month > 12) {
            ResponseData<Object> response = new ResponseData<>();
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Bulan harus antara 1-12");
            response.setData(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        if (year < 2000 || year > 2100) {
            ResponseData<Object> response = new ResponseData<>();
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Tahun tidak valid");
            response.setData(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        DashboardResponseDto dashboardData = dashboardService.getDashboard(month, year);

        ResponseData<DashboardResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data dashboard berhasil diambil");
        response.setData(dashboardData);

        return ResponseEntity.ok(response);
            
    }
}
