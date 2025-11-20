package com.backend.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.backend.booking.dto.BookingDto;
import com.backend.booking.dto.BookingResponseDto;
import com.backend.booking.dto.BookingUpdateDto;
import com.backend.booking.model.entity.Booking;

@Mapper(componentModel = "spring", uses = {BookingConsumptionMapper.class})
public interface BookingMapper {

    @Mapping(target = "roomId", source = "room.id")
    @Mapping(target = "listConsumptions", source = "bookingConsumptions")
    @Mapping(target = "officeName", source = "room.office.name")
    @Mapping(target = "roomName", source = "room.name")
    BookingResponseDto toDto(Booking booking);

    @Mapping(target = "room.id", source = "roomId")
    @Mapping(target = "bookingConsumptions", source = "listConsumptions")
    Booking toEntity(BookingDto bookingDto);

    @Mapping(target = "roomId", source = "room.id")
    BookingUpdateDto updateToDto(Booking booking);

    @Mapping(target = "room.id", source = "roomId")
    Booking updateDtoToEntity(BookingUpdateDto bookingDto);

}
