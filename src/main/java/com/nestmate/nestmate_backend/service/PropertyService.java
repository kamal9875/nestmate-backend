package com.nestmate.nestmate_backend.service;

import com.nestmate.nestmate_backend.entity.Property;
import com.nestmate.nestmate_backend.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(
            PropertyRepository propertyRepository) {

        this.propertyRepository = propertyRepository;
    }

    public Property create(Property property) {

        return propertyRepository.save(property);
    }

    public List<Property> getAll() {

        return propertyRepository.findAll();
    }

    public Property getById(Long id) {

        return propertyRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Property not found"));
    }

    public List<Property> searchByArea(
            String area) {

        return propertyRepository
                .findByAreaIgnoreCase(area);
    }

    public void delete(Long id) {

        propertyRepository.deleteById(id);
    }
}