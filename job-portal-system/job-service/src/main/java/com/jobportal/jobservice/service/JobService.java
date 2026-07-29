package com.jobportal.jobservice.service;

import com.jobportal.jobservice.dto.JobDTO;
import com.jobportal.jobservice.entity.Job;
import com.jobportal.jobservice.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repository;

    public Job createJob(JobDTO dto) {

        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setDescription(dto.getDescription());
        job.setCompany(dto.getCompany());

        return repository.save(job);
    }

    public List<Job> getAllJobs() {
        return repository.findAll();
    }
}