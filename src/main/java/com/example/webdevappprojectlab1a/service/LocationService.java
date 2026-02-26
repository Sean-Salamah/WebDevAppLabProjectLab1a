package com.example.webdevappprojectlab1a.service;

import com.example.webdevappprojectlab1a.domain.Location;
import com.example.webdevappprojectlab1a.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository locationRepository;


    public LocationService(LocationRepository locationRepository)
    {
        this.locationRepository = locationRepository;


    }

    public List<Location> getAllLocations(){return locationRepository.findAll();}
    public Location addLocation(Location location)
    {
        return (Location) locationRepository.save(location);
    }
}
