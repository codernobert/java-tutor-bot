package com.tutorbot.pdf.service.impl;

import com.tutorbot.pdf.model.request.QuizQuestion;
import com.tutorbot.pdf.service.QuizGenerator;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class QuizGeneratorImpl implements QuizGenerator {

    private final Map<String, String> chapters;

    public QuizGeneratorImpl(Map<String, String> chapters) {
        this.chapters = chapters;
    }

    /**
     * Generate quiz questions for a given chapter
     */
    public List<QuizQuestion> generate(String chapterTitle) {
        List<QuizQuestion> quiz = new ArrayList<>();
        String content = chapters.get(chapterTitle);
        if (content == null) return quiz;

        // Split into sentences
        String[] sentences = content.split("\\.\\s+");

        // Very simple heuristic: pick sentences containing key words
        Pattern questionPattern = Pattern.compile("(definition|example|keyword|Tip|Important)", Pattern.CASE_INSENSITIVE);

        for (String sentence : sentences) {
            Matcher matcher = questionPattern.matcher(sentence);
            if (matcher.find()) {
                String question = sentence.trim();
                String answer = "Refer to the chapter content: " + sentence.trim();
                quiz.add(new QuizQuestion(question, answer));
            }
        }

        return quiz;
    }
}
