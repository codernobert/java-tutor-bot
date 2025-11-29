package com.tutorbot.pdf.util;



import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class ChapterLoader {

    private final Path dataDir;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ChapterLoader(String dataFolder) {
        this.dataDir = Paths.get(dataFolder);
    }

    /**
     * Loads all JSON chapter files into memory
     * @return Map<chapterTitle, chapterContent>
     */
    public Map<String, String> loadChapters() throws IOException {
        Map<String, String> chapters = new LinkedHashMap<>();

        if (!Files.exists(dataDir) || !Files.isDirectory(dataDir)) {
            throw new IOException("Data folder does not exist: " + dataDir.toAbsolutePath());
        }

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dataDir, "*.json")) {
            for (Path path : stream) {
                JsonNode node = objectMapper.readTree(path.toFile());
                String title = node.get("title").asText();
                String content = node.get("content").asText();
                chapters.put(title, content);
            }
        }

        System.out.println("Loaded " + chapters.size() + " chapters.");
        return chapters;
    }
}
