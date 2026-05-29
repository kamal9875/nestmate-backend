package com.nestmate.nestmate_backend.service;

import com.nestmate.nestmate_backend.entity.FlatmatePost;
import com.nestmate.nestmate_backend.repository.FlatmatePostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlatmateService {

    private final FlatmatePostRepository repository;

    public FlatmateService(
            FlatmatePostRepository repository) {

        this.repository = repository;
    }

    public FlatmatePost create(
            FlatmatePost post) {

        return repository.save(post);
    }

    public List<FlatmatePost> getAll() {

        return repository.findAll();
    }

    public FlatmatePost getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Flatmate post not found"));
    }

    public List<FlatmatePost> searchByArea(
            String area) {

        return repository
                .findByPreferredAreaIgnoreCase(area);
    }

    public void delete(Long id) {

        repository.deleteById(id);
    }
}