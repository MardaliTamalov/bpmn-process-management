package com.example.bpmnprocessmanagement.controller;

import com.example.bpmnprocessmanagement.dto.*;
import com.example.bpmnprocessmanagement.service.ProcessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/process")
@RequiredArgsConstructor
public class BpmnProcessController {
    private final ProcessService processService;

    @PostMapping("/start")
    public ResponseEntity<StartProcessResponseDto> startProcess(@RequestBody StartProcessRequestDto request) {

        StartProcessResponseDto response = processService.startProcess(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponseDto>> getTasks() {

        List<TaskResponseDto> tasks = processService.getTasks();
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/complete")
    public ResponseEntity<Void> completeTask(@RequestBody CompleteTaskRequestDto request) {

        processService.completeTask(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/result")
    public ResponseEntity<List<ProcessResultResponseDto>> getResults() {
        return ResponseEntity.ok(processService.getResults());
    }
}
