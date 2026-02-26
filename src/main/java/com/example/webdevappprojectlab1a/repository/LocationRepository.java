package com.example.webdevappprojectlab1a.repository;

import com.example.webdevappprojectlab1a.domain.Location;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocationRepository extends JpaRepository<Location, Long> {
    @Override
    Optional<Location> findById(Long locationId);
}
