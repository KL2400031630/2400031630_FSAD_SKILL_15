package com.klef.eduerpbackend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @PostMapping("/add")
    public String addAdmin() {
        return "Admin added successfully (Secured Access)";
    }

    @DeleteMapping("/delete")
    public String deleteAdmin() {
        return "Admin deleted successfully (Secured Access)";
    }
}
