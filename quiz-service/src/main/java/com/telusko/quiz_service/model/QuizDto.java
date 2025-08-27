package com.telusko.quiz_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class QuizDto {

    String category;
    int numQuestions;
    String title;
}
