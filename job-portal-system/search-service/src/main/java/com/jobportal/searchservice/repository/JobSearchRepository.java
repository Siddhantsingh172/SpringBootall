package com.jobportal.searchservice.repository;

import com.jobportal.searchservice.entity.JobSearch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobSearchRepository extends JpaRepository<JobSearch, Long> {

    List<JobSearch> findByTitleContaining(String title);

    List<JobSearch> findByCompanyContaining(String company);
}