package com.quizapp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quizapp.dto.QuizDTO;
import com.quizapp.dto.SubmitAnswerDTO;
import com.quizapp.entity.Quiz;
import com.quizapp.service.QuizService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @PostMapping("/add")
    public Quiz addQuiz(@RequestBody QuizDTO dto) {
        return quizService.addQuiz(dto);
    }

    @GetMapping("/all")
    public List<Quiz> getAllQuizzes() {
        return quizService.getAllQuizzes();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteQuizById(@PathVariable Long id) {
        quizService.deleteQuizById(id);
    }

    @GetMapping("/{id}/questions")
    public List<Quiz> getQuestionsNoAnswer(@PathVariable Long id) {
        return quizService.getQuestionsNoAnswer(id);
    }

    @PostMapping("/{id}/submit")
    public Map<String, Integer> submitAnswers(@PathVariable Long id, @RequestBody SubmitAnswerDTO dto) {
        int score = quizService.submitAnswers(dto.getAnswers(), id);
        int total = dto.getAnswers().size();
        return Map.of("score", score, "total", total);
    }
}
