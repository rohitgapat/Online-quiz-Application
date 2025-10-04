package com.quizapp.dto;

import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubmitAnswerDTO {
    private Long quizId;
    private Map<Long, Integer> answers; // questionId -> selectedOptionIndex
}
