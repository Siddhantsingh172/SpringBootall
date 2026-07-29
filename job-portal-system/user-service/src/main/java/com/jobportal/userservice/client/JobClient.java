package com.jobportal.userservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "job-service")
public interface JobClient {

    @GetMapping("/api/jobs")
    String getJobs();
}