package com.digiskill.academy.controller;

import com.digiskill.academy.dto.RegistrationRequest;
import com.digiskill.academy.dto.WorkshopResponse;
import com.digiskill.academy.response.RegistrationResponse;
import com.digiskill.academy.service.WorkshopService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workshop")
@CrossOrigin("*")
public class WorkshopController {

    private final WorkshopService service;

    public WorkshopController(WorkshopService service) {
        this.service = service;
    }

    @GetMapping
    public WorkshopResponse getWorkshop() {
        return service.getWorkshopDetails();
    }

    @PostMapping("/register")
    public RegistrationResponse register(
            @Valid @RequestBody RegistrationRequest req
    ) {
        return service.register(
                req.getName(),
                req.getEmail(),
                req.getWorkshopId()
        );
    }
}
