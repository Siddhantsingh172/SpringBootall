package com.jobportal.applicationservice.service;

import com.jobportal.applicationservice.dto.ApplicationDTO;
import com.jobportal.applicationservice.entity.JobApplication;
import com.jobportal.applicationservice.repository.ApplicationRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public JobApplication apply(ApplicationDTO dto) {

        JobApplication app = new JobApplication();
        app.setUserId(dto.getUserId());
        app.setJobId(dto.getJobId());
        app.setStatus("APPLIED");

        JobApplication saved = repository.save(app);

        // 🔥 send event
        rabbitTemplate.convertAndSend(
                "application.exchange",
                "job.applied",
                "User " + dto.getUserId() + " applied for job " + dto.getJobId()
        );

        return saved;
    }
}