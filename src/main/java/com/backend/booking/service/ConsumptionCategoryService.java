package com.backend.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.ConsumptionCategoryDto;
import com.backend.booking.exception.NotFoundException;
import com.backend.booking.mapper.ConsumptionCategoryMapper;
import com.backend.booking.model.entity.ConsumptionCategory;
import com.backend.booking.model.repository.ConsumptionCategoryRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ConsumptionCategoryService {
    
    @Autowired
    private ConsumptionCategoryRepository consumptionCategoryRepository;

    @Autowired
    private ConsumptionCategoryMapper consumptionMapper;

    public ConsumptionCategoryDto create(ConsumptionCategoryDto dto){
        ConsumptionCategory consumption = consumptionMapper.toEntity(dto);
        ConsumptionCategory saved = consumptionCategoryRepository.save(consumption);

        return consumptionMapper.toDto(saved);
    }

    public List<ConsumptionCategoryDto> list(){
        List<ConsumptionCategory> consumptionList = consumptionCategoryRepository.findAll();
        return consumptionList.stream()
            .map(consumptionMapper::toDto)
            .toList();
    }

    public ConsumptionCategoryDto detail(Long id){
        ConsumptionCategory consumption = consumptionCategoryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Consumption not found with ID " + id));

        return consumptionMapper.toDto(consumption);
    }

    public ConsumptionCategoryDto update(Long id, ConsumptionCategoryDto dto){
        ConsumptionCategory consumption = consumptionCategoryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Consumption not found with ID " + id));

        consumption.setName(dto.getName());
        consumption.setMaxPrice(dto.getMaxPrice());

        ConsumptionCategory saved = consumptionCategoryRepository.save(consumption);
        return consumptionMapper.toDto(saved);
    }

    public void delete(Long id){
        ConsumptionCategory consumption = consumptionCategoryRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Consumption not found with ID " + id));

        consumptionCategoryRepository.deleteById(consumption.getId());
    }

}
