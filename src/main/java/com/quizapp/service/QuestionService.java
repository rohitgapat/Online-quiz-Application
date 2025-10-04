package com.quizapp.service;

import com.quizapp.dto.QuestionDTO;
import com.quizapp.entity.Question;

import java.util.List;

public interface QuestionService {
    Question addQuestion(QuestionDTO dto);
    void deleteQuestion(Long id);
    void deleteAllQuestions();
}
