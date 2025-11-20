package com.backend.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.RoomDto;
import com.backend.booking.dto.RoomResponseDto;
import com.backend.booking.exception.NotFoundException;
import com.backend.booking.mapper.RoomMapper;
import com.backend.booking.model.entity.Office;
import com.backend.booking.model.entity.Room;
import com.backend.booking.model.repository.OfficeRepository;
import com.backend.booking.model.repository.RoomRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RoomService {
    
    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private OfficeRepository officeRepository;

    @Autowired
    private RoomMapper roomMapper;

    public RoomResponseDto create(RoomDto dto){
        Room room = roomMapper.toEntity(dto);

        Office office = officeRepository.findById(dto.getOfficeId())
            .orElseThrow(() -> new NotFoundException("Office not found with ID " + dto.getOfficeId()));
        
        room.setOffice(office);
        Room saved = roomRepository.save(room);
        return roomMapper.toDto(saved);
    }

    public List<RoomResponseDto> list() {
        List<Room> roomList = roomRepository.findAll();
        return roomList.stream()
                .map(roomMapper::toDto)
                .toList();
    }

    public RoomResponseDto detail(Long id){
        Room room = roomRepository.findById(id).
            orElseThrow(() -> new NotFoundException("Room not found with ID " + id));

        return roomMapper.toDto(room);
    }

    public RoomResponseDto update(Long id, RoomDto dto){
        Room room = roomRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Room not found with iD " + id));

        room.setName(dto.getName());
        room.setCapacity(dto.getCapacity());
        
        if(!room.getOffice().getId().equals(dto.getOfficeId())){
            Office office = officeRepository.findById(dto.getOfficeId())
                .orElseThrow(() -> new NotFoundException("Office not found with iD " + dto.getOfficeId()));
            
            room.setOffice(office);
        }

        Room updatedRoom = roomRepository.save(room);
        return roomMapper.toDto(updatedRoom);
    }

    public void delete(Long id){
        Room room = roomRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Room not found"));
        
        roomRepository.deleteById(room.getId());
    }

}
