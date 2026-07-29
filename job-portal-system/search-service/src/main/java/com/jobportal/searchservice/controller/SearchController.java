package com.jobportal.searchservice.controller;

import com.jobportal.searchservice.entity.JobSearch;
import com.jobportal.searchservice.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    @Autowired
    private SearchService service;

    @GetMapping("/title")
    public List<JobSearch> searchByTitle(@RequestParam String title) {
        return service.searchByTitle(title);
    }

    @GetMapping("/company")
    public List<JobSearch> searchByCompany(@RequestParam String company) {
        return service.searchByCompany(company);
    }
}