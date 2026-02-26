package com.example.webdevappprojectlab1a.api;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/locations")
@CrossOrigin(origins="http://localhost:5173")
public class AdminController {
}