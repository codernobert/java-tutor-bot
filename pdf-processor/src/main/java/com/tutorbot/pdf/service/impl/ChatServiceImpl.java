package com.tutorbot.pdf.service.impl;

import com.tutorbot.pdf.model.request.QuizQuestion;
import com.tutorbot.pdf.service.ChatService;
import com.tutorbot.pdf.service.QuizGenerator;
import com.tutorbot.pdf.service.SearchService;
import com.tutorbot.pdf.service.Summarizer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private final SearchService searchService;
    private final Summarizer summarizer;
    private final QuizGenerator quizGenerator;

    public ChatServiceImpl(SearchService searchService,
                           Summarizer summarizer,
                           QuizGenerator quizGenerator) {
        this.searchService = searchService;
        this.summarizer = summarizer;
        this.quizGenerator = quizGenerator;
    }

    /**
     * Process user message and return response
     */
    public String chat(String message) {

        String msg = message.toLowerCase().trim();

        // --- Handle quiz requests ---
        if (msg.startsWith("quiz")) {
            // Example: "quiz Chapter_1"
            String[] parts = msg.split(" ", 2);
            if (parts.length < 2) return "Please specify a chapter for the quiz, e.g., 'quiz Chapter_1'";
            String chapter = parts[1];
            List<QuizQuestion> questions = quizGenerator.generate(chapter);
            if (questions.isEmpty()) return "No quiz questions found for " + chapter;
            StringBuilder sb = new StringBuilder("Quiz for " + chapter + ":\n");
            for (int i = 0; i < questions.size(); i++) {
                sb.append(i + 1).append(". ").append(questions.get(i).getQuestion()).append("\n");
            }
            return sb.toString();
        }

        // --- Handle summary requests ---
        if (msg.startsWith("summary")) {
            // Example: "summary Chapter_1"
            String[] parts = msg.split(" ", 2);
            if (parts.length < 2) return "Please specify a chapter for summary, e.g., 'summary Chapter_1'";
            String chapter = parts[1];
            List<String> summary = summarizer.summarize(chapter, 3);
            if (summary.isEmpty()) return "No summary found for " + chapter;
            return String.join("\n", summary);
        }

        // --- Handle keyword questions ---
        List<String> searchResults = searchService.search(msg);
        if (!searchResults.isEmpty()) {
            // Return top 3 paragraphs
            int limit = Math.min(3, searchResults.size());
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < limit; i++) {
                sb.append("- ").append(searchResults.get(i)).append("\n");
            }
            return sb.toString();
        }

        return "Sorry, I couldn't find an answer. Try rephrasing your question or specifying a chapter.";
    }
}
