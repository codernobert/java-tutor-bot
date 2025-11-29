package com.tutorbot.pdf.service.impl;

import com.tutorbot.pdf.service.SearchService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SearchServiceImpl implements SearchService {

    private final Map<String, String> chapters;

    public SearchServiceImpl(Map<String, String> chapters) {
        this.chapters = chapters;
    }


    /**
     * Search all chapters for a keyword (case-insensitive)
     * Returns matching paragraphs
     */
    public List<String> search(String query) {
        String lowerQuery = query.toLowerCase();

        return chapters.values().stream()
                .flatMap(content -> Arrays.stream(content.split("\\n\\n"))) // split paragraphs
                .filter(paragraph -> paragraph.toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }
}