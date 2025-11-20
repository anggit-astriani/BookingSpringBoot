package com.backend.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.backend.booking.dto.BookingConsumptionCreateDto;
import com.backend.booking.dto.BookingConsumptionDto;
import com.backend.booking.dto.BookingConsumptionResponseDto;
import com.backend.booking.model.entity.BookingConsumption;

@Mapper(componentModel = "spring")
public interface BookingConsumptionMapper {
    
    @Mapping(target = "bookingId", source = "booking.id")
    @Mapping(target = "consumptionId", source = "consumptionCategory.id")
    @Mapping(target = "name", source = "consumptionCategory.name")
    BookingConsumptionDto toDto(BookingConsumption bookingConsumption);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "booking.id", source = "bookingId")
    @Mapping(target = "consumptionCategory.id", source = "consumptionId")
    BookingConsumption toEntity(BookingConsumptionDto bookingConsumptionDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "booking.id", source = "bookingId")
    @Mapping(target = "consumptionCategory.id", source = "consumptionId")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    BookingConsumption requestDtoToEntity(BookingConsumptionCreateDto dto);

    @Mapping(source = "booking.id", target = "bookingId")
    @Mapping(source = "booking.room.office.name", target = "officeName")
    @Mapping(source = "booking.room.name", target = "roomName")
    @Mapping(source = "consumptionCategory.id", target = "consumptionId")
    @Mapping(source = "consumptionCategory.name", target = "consumptionName")
    BookingConsumptionResponseDto entityToResponseDto(BookingConsumption entity);
}
