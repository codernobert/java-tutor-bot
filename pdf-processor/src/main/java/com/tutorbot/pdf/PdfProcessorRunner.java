package com.tutorbot.pdf;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Stream;

public class PdfProcessorRunner {

    public static void main(String[] args) throws IOException {

        // Folder containing PDFs
        Path pdfFolder = Paths.get("pdf-processor/src/main/resources/pdf");

        // Folder to save chunks
        Path dataDir = Paths.get("pdf-processor/src/main/resources/data");
        if (!Files.exists(dataDir)) {
            Files.createDirectories(dataDir);
        }

        // Process all PDF files in the folder
        try (Stream<Path> paths = Files.list(pdfFolder)) {
            paths.filter(path -> path.toString().toLowerCase().endsWith(".pdf"))
                    .forEach(pdfPath -> {
                        try {
                            System.out.println("Processing PDF: " + pdfPath.getFileName());

                            // 1. Extract
                            String raw = PdfExtractor.extractText(pdfPath.toString());
                            System.out.println("Extracted raw text length: " + raw.length());

                            // 2. Clean
                            String cleaned = TextCleaner.clean(raw);
                            System.out.println("Cleaned text length: " + cleaned.length());

                            // 3. Chunk
                            List<String> chunks = TextChunker.chunk(cleaned, 1200);
                            System.out.println("Chunks created: " + chunks.size());

                            // 4. Save all chunks automatically, prefix filename with PDF name
                            String pdfName = pdfPath.getFileName().toString().replace(".pdf", "");
                            for (int i = 0; i < chunks.size(); i++) {
                                Path chunkFile = dataDir.resolve(pdfName + "_chunk_" + i + ".txt");
                                Files.write(chunkFile, chunks.get(i).getBytes());
                            }

                            System.out.println("Saved all chunks for " + pdfName);

                        } catch (IOException e) {
                            System.err.println("Error processing PDF " + pdfPath + ": " + e.getMessage());
                        }
                    });
        }

        System.out.println("All PDFs processed!");
    }
}
