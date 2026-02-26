package com.example.webdevappprojectlab1a.repository;

import com.example.webdevappprojectlab1a.domain.Location;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {



}
