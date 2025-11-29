package com.tutorbot.pdf.util;

import java.util.ArrayList;
import java.util.List;

public class TextChunker {

    public static List<String> chunk(String text, int maxChunkSize) {
        List<String> chunks = new ArrayList<>();

        int length = text.length();
        int start = 0;

        while (start < length) {
            int end = Math.min(start + maxChunkSize, length);
            chunks.add(text.substring(start, end));
            start = end;
        }

        return chunks;
    }
}
