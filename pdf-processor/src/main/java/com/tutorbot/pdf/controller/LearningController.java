package com.tutorbot.pdf.controller;


import com.tutorbot.pdf.model.request.QuizQuestion;
import com.tutorbot.pdf.service.QuizGenerator;
import com.tutorbot.pdf.service.Summarizer;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/learn")
public class LearningController {

    private final QuizGenerator quizGenerator;
    private final Summarizer summarizer;

    public LearningController(QuizGenerator quizGenerator, Summarizer summarizer) {
        this.quizGenerator = quizGenerator;
        this.summarizer = summarizer;
    }

    @GetMapping("/quiz")
    public Flux<QuizQuestion> getQuiz(@RequestParam String chapter) {
        List<QuizQuestion> quiz = quizGenerator.generate(chapter);
        return Flux.fromIterable(quiz);
    }

    @GetMapping("/summary")
    public Flux<String> getSummary(@RequestParam String chapter, @RequestParam(defaultValue = "3") int topN) {
        List<String> summary = summarizer.summarize(chapter, topN);
        return Flux.fromIterable(summary);
    }
}
