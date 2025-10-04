package com.quizapp.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {
    private Long quizId;
    private String text;
    private List<String> options;
    private Integer correctOptionIndex;
}
