package com.backend.booking.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.booking.model.entity.Office;

@Repository
public interface OfficeRepository extends JpaRepository<Office, Long>{
    
}
