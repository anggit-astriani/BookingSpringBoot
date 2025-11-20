package com.backend.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.booking.dto.BookingConsumptionCreateDto;
import com.backend.booking.dto.BookingConsumptionResponseDto;
import com.backend.booking.dto.BookingResponseDto;
import com.backend.booking.dto.ResponseData;
import com.backend.booking.service.BookingConsumptionService;

@RestController
@RequestMapping("/api/booking-consumption")
public class BookingConsumption {
    
    @Autowired
    private BookingConsumptionService bookingConsumptionService;

    @PostMapping
    public ResponseEntity<ResponseData<BookingConsumptionResponseDto>> create(@RequestBody BookingConsumptionCreateDto request){
        BookingConsumptionResponseDto savedData = bookingConsumptionService.create(request);

        ResponseData<BookingConsumptionResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Data booking consumption created successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
