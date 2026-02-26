package com.example.webdevappprojectlab1a.api;

import com.example.webdevappprojectlab1a.domain.Location;
import com.example.webdevappprojectlab1a.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/location")
public class LocationController
{
    private final LocationService locationService;

    public LocationController(LocationService locationService)
    {
        this.locationService=locationService;
    }

    @GetMapping
    public List<Location> getAllLocations(){
        return locationService.getAllLocations();
}

@PostMapping
@ResponseStatus(HttpStatus.CREATED)
    public Location createLocation(@RequestBody Location location)
{
    return locationService.addLocation(location);
}
}
