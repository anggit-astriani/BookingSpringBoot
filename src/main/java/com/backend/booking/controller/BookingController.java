package com.backend.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.booking.dto.BookingDto;
import com.backend.booking.dto.BookingResponseDto;
import com.backend.booking.dto.BookingUpdateDto;
import com.backend.booking.dto.ConsumptionCategoryDto;
import com.backend.booking.dto.ResponseData;
import com.backend.booking.dto.RoomResponseDto;
import com.backend.booking.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<ResponseData<BookingResponseDto>> create(@Valid @RequestBody BookingDto booking){
        BookingResponseDto savedData = bookingService.create(booking);

        ResponseData<BookingResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Data created successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ResponseData<List<BookingResponseDto>>> list(){
        List<BookingResponseDto> savedData = bookingService.list();

        ResponseData<List<BookingResponseDto>> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseData<BookingResponseDto>> detail(@PathVariable Long id){
        BookingResponseDto savedData = bookingService.detail(id);

        ResponseData<BookingResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseData<BookingResponseDto>> update(@PathVariable("id") Long id, @Valid @RequestBody BookingUpdateDto booking){

        BookingResponseDto savedData = bookingService.update(id, booking);

        ResponseData<BookingResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data updated successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseData<Void>>  delete(@PathVariable Long id){
        bookingService.delete(id);

        ResponseData<Void> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data deleted successfully");

        return ResponseEntity.ok().body(response);
    }
}
