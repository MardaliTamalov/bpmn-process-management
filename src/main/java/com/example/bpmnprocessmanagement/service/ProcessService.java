package com.example.bpmnprocessmanagement.service;

import com.example.bpmnprocessmanagement.dto.*;
import lombok.RequiredArgsConstructor;
import org.activiti.engine.HistoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ProcessService {

    private final RuntimeService runtimeService;
    private final TaskService taskService;
    private final HistoryService historyService;

    public StartProcessResponseDto startProcess(StartProcessRequestDto request) {

        Map<String, Object> vars = new HashMap<>();
        vars.put("postValue", request.getPostValue());

        ProcessInstance process = runtimeService.startProcessInstanceByKey("decisionProcess", vars);
        return new StartProcessResponseDto(process.getId());
    }

    public List<TaskResponseDto> getTasks() {
        List<Task> tasks = taskService.createTaskQuery().list();
        List<TaskResponseDto> result = new ArrayList<>();
        for (Task task : tasks) {
            result.add(new TaskResponseDto(task.getId(), task.getName()));
        }
        return result;
    }

    public void completeTask(CompleteTaskRequestDto request) {
        taskService.complete(request.getTaskId());
    }

    public List<ProcessResultResponseDto> getResults() {

        List<HistoricProcessInstance> processes =
                historyService.createHistoricProcessInstanceQuery()
                        .finished()
                        .list();

        List<ProcessResultResponseDto> results = new ArrayList<>();

        for (HistoricProcessInstance process : processes) {

            String processId = process.getId();

            Integer postValue = (Integer) historyService.createHistoricVariableInstanceQuery()
                    .processInstanceId(processId)
                    .variableName("postValue")
                    .singleResult()
                    .getValue();

            Integer randomData = (Integer) historyService.createHistoricVariableInstanceQuery()
                    .processInstanceId(processId)
                    .variableName("randomData")
                    .singleResult()
                    .getValue();

            String executedTask = (String) historyService.createHistoricVariableInstanceQuery()
                    .processInstanceId(processId)
                    .variableName("executedTask")
                    .singleResult()
                    .getValue();

            results.add(new ProcessResultResponseDto(
                    postValue,
                    randomData,
                    postValue + randomData,
                    executedTask
            ));
        }

        return results;
    }
}