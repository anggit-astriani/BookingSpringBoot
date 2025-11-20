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

import com.backend.booking.dto.ConsumptionCategoryDto;
import com.backend.booking.dto.ResponseData;
import com.backend.booking.dto.RoomResponseDto;
import com.backend.booking.service.ConsumptionCategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/consumptions")
public class ConsumptionCategoryController {

    @Autowired
    private ConsumptionCategoryService consumptionCategoryService;
    
    @PostMapping
    public ResponseEntity<ResponseData<ConsumptionCategoryDto>> create(@Valid @RequestBody ConsumptionCategoryDto consumption){
        ConsumptionCategoryDto savedData = consumptionCategoryService.create(consumption);

        ResponseData<ConsumptionCategoryDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Data created successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ResponseData<List<ConsumptionCategoryDto>>> list(){
        List<ConsumptionCategoryDto> savedData = consumptionCategoryService.list();

        ResponseData<List<ConsumptionCategoryDto>> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseData<ConsumptionCategoryDto>> detail(@PathVariable("id") Long id){
        ConsumptionCategoryDto savedData = consumptionCategoryService.detail(id);

        ResponseData<ConsumptionCategoryDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(savedData);

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseData<ConsumptionCategoryDto>> update(@PathVariable("id") Long id, @Valid @RequestBody ConsumptionCategoryDto consumption){
        ConsumptionCategoryDto savedData = consumptionCategoryService.update(id, consumption);

        ResponseData<ConsumptionCategoryDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data updated successfully");
        response.setData(savedData);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseData<Void>> delete(@PathVariable("id") Long id){
        consumptionCategoryService.delete(id);

        ResponseData<Void> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data deleted successfully");

        return ResponseEntity.ok().body(response);
    }
}
