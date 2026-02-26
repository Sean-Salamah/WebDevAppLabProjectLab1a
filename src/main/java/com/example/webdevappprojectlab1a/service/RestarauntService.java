package com.example.webdevappprojectlab1a.service;

import com.example.webdevappprojectlab1a.domain.Location;
import com.example.webdevappprojectlab1a.domain.Restaraunt;
import com.example.webdevappprojectlab1a.repository.LocationRepository;
import com.example.webdevappprojectlab1a.repository.RestarauntRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class RestarauntService {

    private final RestarauntRepository restarauntRepository;

    private final LocationRepository locationRepository;

    public RestarauntService(RestarauntRepository restarauntRepository,LocationRepository locationRepository)
    {
        this.restarauntRepository = restarauntRepository;
        this.locationRepository = locationRepository;


    }

    public List<Restaraunt> getAllRestaraunts(){return restarauntRepository.findAll();}
    public Restaraunt addRestaraunt(
            Long locationId,
            @RequestBody Restaraunt restaraunt) {

        Location location = locationRepository.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        restaraunt.setLocation(location);
        location.getRestaraunts().add(restaraunt);

        return restarauntRepository.save(restaraunt);
    }
    }

