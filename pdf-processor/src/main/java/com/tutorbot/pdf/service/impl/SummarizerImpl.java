package com.tutorbot.pdf.service.impl;

import com.tutorbot.pdf.service.Summarizer;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SummarizerImpl implements Summarizer {

    private final Map<String, String> chapters;

    public SummarizerImpl(Map<String, String> chapters) {
        this.chapters = chapters;
    }

    /**
     * Return top N sentences as a summary
     */
    public List<String> summarize(String chapterTitle, int topN) {
        String content = chapters.get(chapterTitle);
        if (content == null) return Collections.emptyList();

        // Split into sentences
        String[] sentences = content.split("\\.\\s+");

        // Simple heuristic: take the first topN sentences
        return Arrays.stream(sentences)
                .limit(topN)
                .map(String::trim)
                .collect(Collectors.toList());
    }
}
