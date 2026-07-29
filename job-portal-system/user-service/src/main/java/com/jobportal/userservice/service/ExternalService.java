package com.jobportal.userservice.service;

import com.jobportal.userservice.client.JobClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExternalService {

    @Autowired
    private JobClient jobClient;

    @CircuitBreaker(name = "jobService", fallbackMethod = "fallbackResponse")
    @Retry(name = "jobService")
    public String callJobService() {

        return jobClient.getJobs();
    }

    // 🔥 FALLBACK METHOD
    public String fallbackResponse(Exception ex) {
        return "Job Service is down. Please try later.";
    }
}