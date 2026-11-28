package com.quizapp.QuizApplication.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "question")
@JsonPropertyOrder({
        "id",
        "questionTitle",
        "category",
        "difficultyLevel",
        "option1",
        "option2",
        "option3",
        "option4",
        "rightAnswer"
})
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "question_seq")
    @SequenceGenerator(name = "question_seq", sequenceName = "question_seq", allocationSize = 1)
    private Integer id;

    private String questionTitle;
    private String category;
    private String difficultyLevel;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String rightAnswer;
}