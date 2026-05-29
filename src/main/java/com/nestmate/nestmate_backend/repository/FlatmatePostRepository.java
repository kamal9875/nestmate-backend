package com.nestmate.nestmate_backend.repository;

import com.nestmate.nestmate_backend.entity.FlatmatePost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlatmatePostRepository
        extends JpaRepository<FlatmatePost, Long> {

    List<FlatmatePost> findByPreferredAreaIgnoreCase(
            String preferredArea
    );
}