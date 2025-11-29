package com.tutorbot.pdf;

import com.tutorbot.pdf.util.ChapterSplitter;
import com.tutorbot.pdf.util.PdfExtractor;
import com.tutorbot.pdf.util.TextCleaner;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;
import java.util.stream.Stream;

public class PdfProcessorRunner {

    public static void main(String[] args) throws IOException {

        // Folder containing PDFs
        Path pdfFolder = Paths.get("pdf-processor/src/main/resources/pdf");

        // Folder to save chapters
        Path dataDir = Paths.get("pdf-processor/src/main/resources/data");
        if (!Files.exists(dataDir)) {
            Files.createDirectories(dataDir);
        }

        // Process all PDF files in the folder
        try (Stream<Path> paths = Files.list(pdfFolder)) {
            paths.filter(path -> path.toString().toLowerCase().endsWith(".pdf"))
                    .forEach(pdfPath -> {
                        try {
                            System.out.println("===============================================");
                            System.out.println("Processing PDF: " + pdfPath.getFileName());
                            System.out.println("===============================================");

                            // 1. Extract raw text
                            String raw = PdfExtractor.extractText(pdfPath.toString());
                            System.out.println("Extracted raw text length: " + raw.length());

                            // 2. Clean text
                            String cleaned = TextCleaner.clean(raw);
                            System.out.println("Cleaned text length: " + cleaned.length());

                            // 3. Split into chapters
                            Map<String, String> chapters = ChapterSplitter.splitIntoChapters(cleaned);
                            System.out.println("Chapters detected: " + chapters.size());

                            // PDF name for prefix
                            String pdfName = pdfPath.getFileName().toString().replace(".pdf", "")
                                    .replaceAll("[^a-zA-Z0-9_]", "_");

                            // 4. Save each chapter as TXT + JSON
                            chapters.forEach((chapterTitle, chapterText) -> {
                                try {
                                    // Filename is safe: pdfName + chapterTitle
                                    String chapterFileName = pdfName + "_" + chapterTitle;

                                    // TXT file
                                    Path txtFile = dataDir.resolve(chapterFileName + ".txt");
                                    Files.writeString(txtFile, chapterText);
                                    System.out.println("Saved TXT: " + txtFile.getFileName());

                                    // JSON file
                                    Path jsonFile = dataDir.resolve(chapterFileName + ".json");
                                    String jsonContent = toJson(chapterTitle, chapterText);
                                    Files.writeString(jsonFile, jsonContent);
                                    System.out.println("Saved JSON: " + jsonFile.getFileName());

                                } catch (IOException e) {
                                    System.err.println("Error saving chapter: " + chapterTitle);
                                    e.printStackTrace();
                                }
                            });

                            System.out.println("Finished processing: " + pdfName);
                            System.out.println();

                        } catch (IOException e) {
                            System.err.println("Error processing PDF " + pdfPath + ": " + e.getMessage());
                        }
                    });
        }

        System.out.println("All PDFs processed successfully!");
    }

    private static String toJson(String title, String content) {
        return "{\n" +
                "  \"title\": \"" + escapeJson(title) + "\",\n" +
                "  \"content\": \"" + escapeJson(content) + "\"\n" +
                "}";
    }

    private static String escapeJson(String s) {
        return s
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "")
                // Remove control chars
                .replaceAll("[\\p{Cntrl}&&[^\r\n\t]]", "");
    }

}
