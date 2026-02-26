package com.example.webdevappprojectlab1a.api;

import com.example.webdevappprojectlab1a.domain.Location;
import com.example.webdevappprojectlab1a.domain.Restaraunt;
import com.example.webdevappprojectlab1a.service.LocationService;
import com.example.webdevappprojectlab1a.service.RestarauntService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/admin/restaraunts")
public class RestarauntController {

    private final RestarauntService restarauntService;

    public RestarauntController(RestarauntService restarauntService)
    {
        this.restarauntService=restarauntService;
    }

    @GetMapping
    public List<Restaraunt> getAllRestaraunts(){
        return restarauntService.getAllRestaraunts();
    }

    @PostMapping("/{locationId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Restaraunt createRestaraunt(@PathVariable Long locationId,@RequestBody Restaraunt restaraunt)
    {
        return restarauntService.addRestaraunt(locationId,restaraunt);
    }
}
