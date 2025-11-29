package com.tutorbot.pdf.service;

import java.util.List;

public interface Summarizer {

    List<String> summarize(String chapterTitle, int topN);

}
