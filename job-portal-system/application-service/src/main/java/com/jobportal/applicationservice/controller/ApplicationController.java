package com.jobportal.applicationservice.controller;

import com.jobportal.applicationservice.dto.ApplicationDTO;
import com.jobportal.applicationservice.entity.JobApplication;
import com.jobportal.applicationservice.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping
    public JobApplication apply(@RequestBody ApplicationDTO dto) {
        return service.apply(dto);
    }
}