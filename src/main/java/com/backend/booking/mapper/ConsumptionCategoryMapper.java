package com.backend.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.backend.booking.dto.ConsumptionCategoryDto;
import com.backend.booking.model.entity.ConsumptionCategory;

@Mapper(componentModel = "spring")
public interface ConsumptionCategoryMapper {
    
    ConsumptionCategoryDto toDto(ConsumptionCategory consumptionCategory);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bookingConsumptions", ignore = true)
    ConsumptionCategory toEntity(ConsumptionCategoryDto consumptionCategoryDto);

}
