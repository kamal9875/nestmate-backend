package com.nestmate.nestmate_backend.controller;

import com.nestmate.nestmate_backend.entity.FlatmatePost;
import com.nestmate.nestmate_backend.service.FlatmateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flatmates")
public class FlatmateController {

    private final FlatmateService flatmateService;

    public FlatmateController(
            FlatmateService flatmateService) {

        this.flatmateService = flatmateService;
    }

    @PostMapping
    public FlatmatePost createFlatmatePost(
            @RequestBody FlatmatePost post) {

        return flatmateService.create(post);
    }

    @GetMapping
    public List<FlatmatePost> getAllFlatmates() {

        return flatmateService.getAll();
    }

    @GetMapping("/{id}")
    public FlatmatePost getFlatmateById(
            @PathVariable Long id) {

        return flatmateService.getById(id);
    }

    @GetMapping("/search")
    public List<FlatmatePost> searchByArea(
            @RequestParam String area) {

        return flatmateService.searchByArea(area);
    }

    @DeleteMapping("/{id}")
    public String deleteFlatmate(
            @PathVariable Long id) {

        flatmateService.delete(id);

        return "Flatmate Post Deleted Successfully";
    }
}