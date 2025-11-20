// BookingConsumptionService.java (BUKAN BookingConsumption.java)
package com.backend.booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.BookingConsumptionCreateDto;
import com.backend.booking.dto.BookingConsumptionResponseDto;
import com.backend.booking.mapper.BookingConsumptionMapper;
import com.backend.booking.model.entity.Booking;
import com.backend.booking.model.entity.BookingConsumption;
import com.backend.booking.model.entity.ConsumptionCategory;
import com.backend.booking.model.repository.BookingConsumptionRepository;
import com.backend.booking.model.repository.BookingRepository;
import com.backend.booking.model.repository.ConsumptionCategoryRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingConsumptionService {

    @Autowired
    private BookingConsumptionRepository bookingConsumptionRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ConsumptionCategoryRepository consumptionCategoryRepository;

    @Autowired
    private BookingConsumptionMapper bookingConsumptionMapper;

    public BookingConsumptionResponseDto create(BookingConsumptionCreateDto dto) {

        Booking booking = bookingRepository.findById(dto.getBookingId().longValue())
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + dto.getBookingId()));

        ConsumptionCategory consumptionCategory = consumptionCategoryRepository.findById(dto.getConsumptionId())
                .orElseThrow(() -> new RuntimeException("ConsumptionCategory not found with id: " + dto.getConsumptionId()));

        BookingConsumption entity = bookingConsumptionMapper.requestDtoToEntity(dto);

        entity.setBooking(booking);
        entity.setConsumptionCategory(consumptionCategory);

        BookingConsumption savedEntity = bookingConsumptionRepository.save(entity);
        return bookingConsumptionMapper.entityToResponseDto(savedEntity);
    }
}