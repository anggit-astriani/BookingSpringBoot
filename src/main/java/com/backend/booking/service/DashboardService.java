package com.backend.booking.service;

import java.text.DateFormatSymbols;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.booking.dto.dashboard.ConsumptionDetailDto;
import com.backend.booking.dto.dashboard.DashboardResponseDto;
import com.backend.booking.dto.dashboard.OfficeDashboardDto;
import com.backend.booking.dto.dashboard.RoomDashboardDto;
import com.backend.booking.model.entity.Booking;
import com.backend.booking.model.entity.BookingConsumption;
import com.backend.booking.model.entity.Office;
import com.backend.booking.model.entity.Room;
import com.backend.booking.model.repository.BookingRepository;
import com.backend.booking.model.repository.OfficeRepository;
import com.backend.booking.model.repository.RoomRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class DashboardService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private OfficeRepository officeRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ConsumptionCategoryService consumptionCategoryService;

    public DashboardResponseDto getDashboard(int month, int year){

        DashboardResponseDto response = new DashboardResponseDto();
        String periode = getMonthName(month) + " " + year;
        response.setPeriode(periode);

        List<Booking> bookings = bookingRepository.findByMonthAndYear(month, year);
        System.out.println("DEBUG: Total bookings ditemukan = " + bookings.size());
        System.out.println("DEBUG: Month = " + month + ", Year = " + year);
        
        for(Booking b : bookings) {
            System.out.println("DEBUG: Booking ID = " + b.getId() + ", Room ID = " + b.getRoom().getId() + ", Consumptions = " + (b.getBookingConsumptions() != null ? b.getBookingConsumptions().size() : 0));
        }

        List<Office> offices = officeRepository.findAll();

        List<OfficeDashboardDto> officeDashboardList = new ArrayList<>();

        for (Office office : offices){
            OfficeDashboardDto officeDashboard = new OfficeDashboardDto();
            officeDashboard.setOfficeId(office.getId());
            officeDashboard.setOfficeName(office.getName());

            List<RoomDashboardDto> roomDashboardList = new ArrayList<>();

            if (office.getRooms() != null){
                for (Room room : office.getRooms()){
                    // Filter bookings untuk room ini
                    List<Booking> roomBookings = bookings.stream()
                        .filter(b -> b.getRoom().getId().equals(room.getId()))
                        .collect(Collectors.toList());
                    
                    // Buat satu RoomDashboardDto per booking
                    for (Booking booking : roomBookings){
                        RoomDashboardDto roomDashboard = processBookingData(room, booking);
                        roomDashboardList.add(roomDashboard);
                    }
                }
            }

            officeDashboard.setRooms(roomDashboardList);
            officeDashboardList.add(officeDashboard);
        }

        response.setOffices(officeDashboardList);

        return response;
    }

    public RoomDashboardDto processBookingData(Room room, Booking booking){
        RoomDashboardDto roomDashboard = new RoomDashboardDto();
        roomDashboard.setBookingId(booking.getId());
        roomDashboard.setRoomId(room.getId());
        roomDashboard.setRoomName(room.getName());

        long totalAmmount = 0;
        Map<String, Integer> consumptionMap = new HashMap<>();

        if(booking.getBookingConsumptions() != null){
            for(BookingConsumption bc : booking.getBookingConsumptions()){
                int amount = bc.getQuantity() * bc.getConsumptionCategory().getMaxPrice();
                totalAmmount = totalAmmount + amount;

                String categoryName = bc.getConsumptionCategory().getName();
                consumptionMap.put(categoryName, consumptionMap.getOrDefault(categoryName, 0) + bc.getQuantity());
                
                System.out.println("DEBUG: Booking " + booking.getId() + " - " + categoryName + " - Quantity: " + bc.getQuantity() + ", Price: " + bc.getConsumptionCategory().getMaxPrice());
            }
        }

        roomDashboard.setTotalConsumptionAmount(totalAmmount);

        Double usagePercentage = calculateUsagePercentage(booking);
        roomDashboard.setUsagePercentage(usagePercentage);

        List<ConsumptionDetailDto> details = consumptionMap.entrySet().stream()
            .map(entry -> {
                ConsumptionDetailDto detail = new ConsumptionDetailDto();
                detail.setCategoryName(entry.getKey());
                detail.setTotalQuantity(entry.getValue());
                return detail;
            })
            .collect(Collectors.toList());

        roomDashboard.setConsumptionDetails(details);
        
        System.out.println("DEBUG: Booking " + booking.getId() + " - Room " + room.getId() + " - Total Amount: " + totalAmmount + ", Details: " + details.size());

        return roomDashboard;
    }

    private Double calculateUsagePercentage(Booking booking) {
        if (booking.getStartTime() == null || booking.getEndTime() == null) {
            return 0.0;
        }

        // Hitung durasi booking dalam jam
        long durationInMinutes = java.time.temporal.ChronoUnit.MINUTES.between(
            booking.getStartTime(), 
            booking.getEndTime()
        );
        double durationInHours = durationInMinutes / 60.0;
        
        // Hitung jumlah hari kerja dalam sebulan (estimasi: 22 hari kerja per bulan)
        int workingDaysInMonth = 22;
        
        // Total jam kerja dalam sebulan (8 jam x 22 hari kerja)
        double totalWorkingHours = workingDaysInMonth * 8.0;
        
        double percentage = (durationInHours / totalWorkingHours) * 100;
        
        return Math.round(percentage * 100.0) / 100.0;
    }

    public String getMonthName(int month){
        return new DateFormatSymbols().getMonths()[month - 1];
    }
    
}