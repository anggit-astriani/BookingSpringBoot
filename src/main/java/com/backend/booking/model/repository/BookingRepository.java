package com.backend.booking.model.repository;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.backend.booking.model.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long>{
    
    // @Query("SELECT b FROM Booking b " +
    //        "WHERE MONTH(b.startTime) = :month " +
    //        "AND YEAR(b.startTime) = :year")
    // List<Booking> findByMonthAndYear(int year, int month);

    @Query("SELECT b FROM Booking b WHERE MONTH(b.bookingDate) = :month AND YEAR(b.bookingDate) = :year")
    List<Booking> findByMonthAndYear(@Param("month") int month, @Param("year") int year);

    // @Query("SELECT b FROM Booking b WHERE b.bookingDate >= :startDate AND b.bookingDate < :endDate")
    // List<Booking> findByMonthAndYear(@Param("startDate") OffsetDateTime startDate, @Param("endDate") OffsetDateTime endDate);
}
