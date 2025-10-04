package com.quizapp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;

    @ElementCollection
    private List<String> options;

    private Integer correctOptionIndex;

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;
}
