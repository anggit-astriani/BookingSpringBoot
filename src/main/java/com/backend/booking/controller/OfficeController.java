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
import com.backend.booking.model.entity.Office;
import com.backend.booking.service.OfficeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/offices")
public class OfficeController {
    
    @Autowired
    private OfficeService officeService;

    @PostMapping
    public ResponseEntity<ResponseData<OfficeDto>> create(@Valid @RequestBody OfficeDto office){
        OfficeDto savedOffice = officeService.create(office);

        ResponseData<OfficeDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Data created successfully");
        response.setData(savedOffice);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ResponseData<List<OfficeDto>>> list(){
        List<OfficeDto> officeList = officeService.list();

        ResponseData<List<OfficeDto>> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(officeList);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseData<OfficeDto>> detail(@PathVariable("id") Long id){
        OfficeDto detailOffice = officeService.detail(id);

        ResponseData<OfficeDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data retrieved successfully");
        response.setData(detailOffice);

        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseData<OfficeDto>> update(@PathVariable("id") Long id, @Valid @RequestBody OfficeDto office){
        OfficeDto savedOffice = officeService.update(id, office);

        ResponseData<OfficeDto> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data updated successfully");
        response.setData(savedOffice);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseData<Void>> delete(@PathVariable("id") Long id){
        officeService.delete(id);

        ResponseData<Void> response = new ResponseData<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Data deleted successfully");

        return ResponseEntity.ok().body(response);
    }
}
