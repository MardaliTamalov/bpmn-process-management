package com.example.bpmnprocessmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProcessResultResponseDto {
    private Integer postValue;
    private Integer randomData;
    private Integer sum;
    private String executedTask; // "A" или "B"
}
