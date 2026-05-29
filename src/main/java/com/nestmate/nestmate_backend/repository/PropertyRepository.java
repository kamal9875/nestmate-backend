package com.nestmate.nestmate_backend.repository;

import com.nestmate.nestmate_backend.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyRepository
        extends JpaRepository<Property, Long> {

    List<Property> findByAreaIgnoreCase(String area);
}