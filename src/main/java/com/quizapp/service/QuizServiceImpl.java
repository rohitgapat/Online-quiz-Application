package com.quizapp.service;

import com.quizapp.dto.QuizDTO;
import com.quizapp.entity.Question;
import com.quizapp.entity.Quiz;
import com.quizapp.repository.QuestionRepository;
import com.quizapp.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;

    @Override
    public Quiz addQuiz(QuizDTO quizDTO) {
        Quiz quiz = new Quiz();
        quiz.setTitle(quizDTO.getTitle());
        return quizRepository.save(quiz);
    }

    @Override
    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    @Override
    public void deleteQuizById(Long id) {
        quizRepository.deleteById(id);
    }

    @Override
    public List<Quiz> getQuestionsNoAnswer(Long quizId) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        // Remove correct answers before sending response
        quiz.getQuestions().forEach(q -> q.setCorrectOptionIndex(null));
        return List.of(quiz);
    }

    @Override
    public int submitAnswers(Map<Long, Integer> answers, Long quizId) {
        List<Question> questions = questionRepository.findByQuizId(quizId);
        int score = 0;
        for (Question q : questions) {
            Integer selected = answers.get(q.getId());
            if (selected != null && selected.equals(q.getCorrectOptionIndex())) {
                score++;
            }
        }
        return score;
    }
}
