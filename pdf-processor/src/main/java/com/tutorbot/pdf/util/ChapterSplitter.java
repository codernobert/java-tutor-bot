package com.tutorbot.pdf.util;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Split text into chapters based on "Chapter X" headings.
 * ✔ Automatically detects all chapters
 * ✔ Preserves order
 */
public class ChapterSplitter {

    private static final Pattern CHAPTER_PATTERN =
            Pattern.compile("(Chapter\\s+(\\d+)\\s*[:\\-]?\\s*(.*?))(?=Chapter\\s+\\d+|$)", Pattern.DOTALL);

    public static Map<String, String> splitIntoChapters(String text) {
        Map<String, String> chapters = new LinkedHashMap<>();

        Matcher matcher = CHAPTER_PATTERN.matcher(text);

        while (matcher.find()) {
            String fullHeader = matcher.group(1).trim();
            String chapterNumber = matcher.group(2).trim();
            String remainder = matcher.group(3).trim();

            // Create a safe short title
            String safeTitle = "Chapter_" + chapterNumber;

            // Full chapter text is header + body
            String block = fullHeader + "\n" + remainder;

            chapters.put(safeTitle, block);
        }

        return chapters;
    }
}