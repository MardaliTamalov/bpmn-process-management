package com.example.bpmnprocessmanagement.service;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class RandomServiceTask implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {

        Long postValue = (Long) execution.getVariable("postValue");

        int randomNumber = new Random().nextInt(100);

        // сохраняем именно случайное число
        execution.setVariable("randomData", randomNumber);
    }
}