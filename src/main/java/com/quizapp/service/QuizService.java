package com.quizapp.service;

import com.quizapp.dto.QuizDTO;
import com.quizapp.entity.Quiz;

import java.util.List;
import java.util.Map;

public interface QuizService {
    Quiz addQuiz(QuizDTO quizDTO);
    List<Quiz> getAllQuizzes();
    void deleteQuizById(Long id);
    List<Quiz> getQuestionsNoAnswer(Long quizId);
    int submitAnswers(Map<Long, Integer> answers, Long quizId);
}
