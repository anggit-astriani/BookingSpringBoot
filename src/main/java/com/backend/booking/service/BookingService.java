package com.backend.booking.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.BookingConsumptionDto;
import com.backend.booking.dto.BookingDto;
import com.backend.booking.dto.BookingResponseDto;
import com.backend.booking.dto.BookingUpdateDto;
import com.backend.booking.exception.NotFoundException;
import com.backend.booking.mapper.BookingMapper;
import com.backend.booking.model.entity.Booking;
import com.backend.booking.model.entity.BookingConsumption;
import com.backend.booking.model.entity.ConsumptionCategory;
import com.backend.booking.model.entity.Room;
import com.backend.booking.model.repository.BookingConsumptionRepository;
import com.backend.booking.model.repository.BookingRepository;
import com.backend.booking.model.repository.ConsumptionCategoryRepository;
import com.backend.booking.model.repository.RoomRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingConsumptionRepository bookingConsumptionRepository;

    @Autowired
    private ConsumptionCategoryRepository consumptionCategoryRepository;

    @Autowired
    private BookingMapper bookingMapper;

    public BookingResponseDto create(BookingDto dto){
        Booking booking = new Booking();
        booking.setBookingDate(dto.getBookingDate());
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setParticipants(dto.getParticipants());

        Room room = roomRepository.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found with ID " + dto.getRoomId()));
        booking.setRoom(room);

        // Simpan terlebih dahulu agar booking memiliki ID
        Booking savedBooking = bookingRepository.save(booking);

        if (dto.getListConsumptions() != null) {

            List<BookingConsumption> bookingConsumptions = new ArrayList<>();

            for (BookingConsumptionDto bcDto : dto.getListConsumptions()) {

                Long categoryId = bcDto.getConsumptionId();
                Integer quantity = bcDto.getQuantity();

                ConsumptionCategory consumption = consumptionCategoryRepository.findById(categoryId)
                        .orElseThrow(() -> new NotFoundException("Consumption category not found with id: " + categoryId));

                BookingConsumption bookingConsumption = new BookingConsumption();
                bookingConsumption.setBooking(savedBooking);
                bookingConsumption.setConsumptionCategory(consumption);
                bookingConsumption.setQuantity(quantity);

                bookingConsumptions.add(bookingConsumption);
            }

            savedBooking.setBookingConsumptions(bookingConsumptions);
            savedBooking = bookingRepository.save(savedBooking);

        }

        return bookingMapper.toDto(savedBooking);
    }

    public List<BookingResponseDto> list(){
        List<Booking> booking = bookingRepository.findAll();
        return booking.stream()
            .map(bookingMapper::toDto)
            .toList();
    }

    public BookingResponseDto detail(Long id){
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Booking not found with ID " + id));

        return bookingMapper.toDto(booking);
    }

    public BookingResponseDto update(Long id, BookingUpdateDto dto){
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Booking not found with ID " + id));

        booking.setBookingDate(dto.getBookingDate());
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setParticipants(dto.getParticipants());

        Room room = roomRepository.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found with ID " + dto.getRoomId()));
        booking.setRoom(room);

        booking.setRoom(room);

        Booking saved = bookingRepository.save(booking);

        return bookingMapper.toDto(saved);
    }

    public void delete(Long id){
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Booking not found with ID " + id));

        bookingRepository.deleteById(booking.getId());
    }
}