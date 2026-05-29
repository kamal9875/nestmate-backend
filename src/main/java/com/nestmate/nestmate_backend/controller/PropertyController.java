package com.nestmate.nestmate_backend.controller;

import com.nestmate.nestmate_backend.entity.Property;
import com.nestmate.nestmate_backend.service.PropertyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(
            PropertyService propertyService) {

        this.propertyService = propertyService;
    }

    @PostMapping
    public Property createProperty(
            @RequestBody Property property) {

        return propertyService.create(property);
    }

    @GetMapping
    public List<Property> getAllProperties() {

        return propertyService.getAll();
    }

    @GetMapping("/{id}")
    public Property getPropertyById(
            @PathVariable Long id) {

        return propertyService.getById(id);
    }

    @GetMapping("/search")
    public List<Property> searchByArea(
            @RequestParam String area) {

        return propertyService.searchByArea(area);
    }

    @DeleteMapping("/{id}")
    public String deleteProperty(
            @PathVariable Long id) {

        propertyService.delete(id);

        return "Property Deleted Successfully";
    }
}