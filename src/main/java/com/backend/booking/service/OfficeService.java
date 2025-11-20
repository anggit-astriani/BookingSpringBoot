package com.backend.booking.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.OfficeDto;
import com.backend.booking.exception.NotFoundException;
import com.backend.booking.model.entity.Office;
import com.backend.booking.model.repository.OfficeRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OfficeService {

    @Autowired
    private OfficeRepository officeRepository;

    public OfficeDto create(OfficeDto dto) {
        Office office = new Office();
        office.setName(dto.getName());
        office.setAddress(dto.getAddress());
        
        Office saved = officeRepository.save(office);

        OfficeDto response = new OfficeDto();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setAddress(saved.getAddress());

        return response;
    }

    public List<OfficeDto> list(){
        // return officeRepository.findAll();
        List<Office> offices = officeRepository.findAll();

        return offices.stream()
            .map(office -> {
                OfficeDto dto = new OfficeDto();
                dto.setId(office.getId());
                dto.setName(office.getName());
                dto.setAddress(office.getAddress());
                return dto;
            })
            .collect(Collectors.toList());
    }

    public OfficeDto detail(Long id){
        Office office = officeRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Office with ID " + id + " not found"));
        
        // return office;
        OfficeDto dto = new OfficeDto();
        dto.setId(office.getId());
        dto.setName(office.getName());
        dto.setAddress(office.getAddress());

        return dto;
    }

    public OfficeDto update(Long id, OfficeDto dto){
        Office office = officeRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Office with ID " + id + " not found"));

        office.setName(dto.getName());
        office.setAddress(dto.getAddress());

        Office saved = officeRepository.save(office);
        
        OfficeDto response = new OfficeDto();
        response.setId(saved.getId());
        response.setName(saved.getName());
        response.setAddress(saved.getAddress());

        return response;
    }

    public void delete(Long id){
        Office office = officeRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Office with ID " + id + " not found"));

        officeRepository.deleteById(office.getId());
    }
    
}
