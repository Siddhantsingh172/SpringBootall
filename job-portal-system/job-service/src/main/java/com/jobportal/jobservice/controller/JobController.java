package com.jobportal.jobservice.controller;

import com.jobportal.jobservice.dto.JobDTO;
import com.jobportal.jobservice.entity.Job;
import com.jobportal.jobservice.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public Job createJob(@RequestBody JobDTO dto) {
        return service.createJob(dto);
    }

    @GetMapping
    public List<Job> getJobs() {
        return service.getAllJobs();
    }
}