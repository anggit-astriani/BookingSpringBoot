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

import com.backend.booking.dto.OfficeDto;
import com.backend.booking.dto.ResponseData;
import com.backend.booking.dto.RoomDto;
import com.backend.booking.dto.RoomResponseDto;
import com.backend.booking.service.RoomService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;
    
    @PostMapping
    public ResponseEntity<ResponseData<RoomResponseDto>> create(@Valid @RequestBody RoomDto room){
        RoomResponseDto savedData = roomService.create(room);

        ResponseData<RoomResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Data created successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ResponseData<List<RoomResponseDto>>> list(){
        List<RoomResponseDto> savedData = roomService.list();

        ResponseData<List<RoomResponseDto>> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseData<RoomResponseDto>> detail(@PathVariable("id") Long id){
        RoomResponseDto savedData = roomService.detail(id);

        ResponseData<RoomResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseData<RoomResponseDto>> update(@PathVariable("id") Long id, @Valid @RequestBody RoomDto room){
        RoomResponseDto savedData = roomService.update(id, room);

        ResponseData<RoomResponseDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data updated successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseData<Void>> delete(@PathVariable Long id){
        roomService.delete(id);

        ResponseData<Void> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data deleted successfully");

        return ResponseEntity.ok().body(response);
    }
}
