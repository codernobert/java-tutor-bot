package com.tutorbot.pdf.config;


import com.tutorbot.pdf.service.QuizGenerator;
import com.tutorbot.pdf.service.SearchService;
import com.tutorbot.pdf.service.Summarizer;
import com.tutorbot.pdf.service.impl.ChatServiceImpl;
import com.tutorbot.pdf.service.impl.QuizGeneratorImpl;
import com.tutorbot.pdf.service.impl.SearchServiceImpl;
import com.tutorbot.pdf.service.impl.SummarizerImpl;
import com.tutorbot.pdf.util.ChapterLoader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.util.Map;

@Configuration
public class AppConfig {

    @Bean
    public SearchServiceImpl searchServiceImpl() throws IOException {
        ChapterLoader loader = new ChapterLoader("pdf-processor/src/main/resources/data");
        Map<String, String> chapters = loader.loadChapters();
        return new SearchServiceImpl(chapters);
    }

    @Bean
    public Map<String, String> chapters() throws IOException {
        ChapterLoader loader = new ChapterLoader("pdf-processor/src/main/resources/data");
        return loader.loadChapters();
    }

    @Bean
    public QuizGeneratorImpl quizGenerator(Map<String, String> chapters) {
        return new QuizGeneratorImpl(chapters);
    }

    @Bean
    public SummarizerImpl summarizer(Map<String, String> chapters) {
        return new SummarizerImpl(chapters);
    }


    @Bean
    public ChatServiceImpl chatService(SearchService searchService,
                                       Summarizer summarizer,
                                       QuizGenerator quizGenerator) {
        return new ChatServiceImpl(searchService, summarizer, quizGenerator);
    }

}
