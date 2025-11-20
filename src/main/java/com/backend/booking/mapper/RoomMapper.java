package com.backend.booking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.backend.booking.dto.RoomDto;
import com.backend.booking.dto.RoomResponseDto;
import com.backend.booking.model.entity.Room;

@Mapper(componentModel = "spring")
public interface RoomMapper {
    
    // RoomMapper INSTANCE = Mappers.getMapper(RoomMapper.class);

    @Mapping(source = "office.id", target = "officeId")
    @Mapping(source = "office.name", target = "officeName")
    RoomResponseDto toDto(Room room);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "booking", ignore = true)
    @Mapping(target = "office", ignore = true)
    Room toEntity(RoomDto roomCreateDTO);

}
