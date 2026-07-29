package com.jobportal.userservice.controller;

import com.jobportal.userservice.service.ExternalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class TestController {

    @Autowired
    private ExternalService service;

    @GetMapping("/jobs")
    public String getJobs() {
        return service.callJobService();
    }
}