package com.example.bpmnprocessmanagement.config;

import lombok.RequiredArgsConstructor;
import org.activiti.spring.SpringProcessEngineConfiguration;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
@RequiredArgsConstructor
public class ActivitiConfig {

    private final SpringProcessEngineConfiguration processEngineConfiguration;

    @PostConstruct
    public void configure() {

        processEngineConfiguration.setDatabaseSchemaUpdate("true");

        processEngineConfiguration.setHistory("full");

    }
}