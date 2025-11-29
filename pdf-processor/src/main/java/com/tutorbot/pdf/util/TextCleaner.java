package com.tutorbot.pdf.util;

public class TextCleaner {

    public static String clean(String raw) {
        String text = raw;

        // Remove page numbers like “Page 12”
        text = text.replaceAll("Page \\d+", "");

        // Remove multiple spaces
        text = text.replaceAll("\\s+", " ");

        // Remove weird artifacts
        text = text.replaceAll("ﬁ", "fi");
        text = text.replaceAll("ﬂ", "fl");

        // Trim
        return text.trim();
    }
}
