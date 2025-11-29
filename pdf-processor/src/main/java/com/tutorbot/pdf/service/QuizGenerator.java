package com.tutorbot.pdf.service;

import com.tutorbot.pdf.model.request.QuizQuestion;

import java.util.List;

public interface QuizGenerator {

    List<QuizQuestion> generate(String chapterTitle);

}
