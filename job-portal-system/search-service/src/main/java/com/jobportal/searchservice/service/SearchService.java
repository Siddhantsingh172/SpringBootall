package com.jobportal.searchservice.service;

import com.jobportal.searchservice.entity.JobSearch;
import com.jobportal.searchservice.repository.JobSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    @Autowired
    private JobSearchRepository repository;

    public List<JobSearch> searchByTitle(String title) {
        return repository.findByTitleContaining(title);
    }

    public List<JobSearch> searchByCompany(String company) {
        return repository.findByCompanyContaining(company);
    }
}