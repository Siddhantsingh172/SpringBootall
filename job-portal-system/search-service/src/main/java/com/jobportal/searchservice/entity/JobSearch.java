package com.jobportal.searchservice.entity;

import jakarta.persistence.*;

@Entity
public class JobSearch {

    @Id
    private Long id;

    private String title;
    private String company;

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
}