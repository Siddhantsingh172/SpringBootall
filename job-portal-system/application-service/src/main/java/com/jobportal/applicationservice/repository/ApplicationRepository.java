package com.jobportal.applicationservice.repository;

import com.jobportal.applicationservice.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<JobApplication, Long> {
}