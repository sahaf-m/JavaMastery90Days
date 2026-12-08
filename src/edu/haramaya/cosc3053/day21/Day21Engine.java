
package edu.haramaya.cosc3053.day21;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day21Engine {

    public static void main(String[] args) {

        // TODO 21.1: Initialize core components
        Path directory = Path.of("day21_data");
        Path file = directory.resolve("character_streams.txt");

        String originalText = """
                Java Character Streams
                BufferedReader and BufferedWriter
                Day 21 - Java Mastery Challenge
                """;

        // TODO 21.2: Execute task logic and validate invariants
        try {
            // Create directory
            Files.createDirectories(directory);

            // Write characters using BufferedWriter
            try (BufferedWriter writer =
                         Files.newBufferedWriter(file)) {

                writer.write(originalText);
            }

            // Read characters using BufferedReader
            StringBuilder readText = new StringBuilder();

            try (BufferedReader reader =
                         Files.newBufferedReader(file)) {

                String line;

                while ((line = reader.readLine()) != null) {
                    readText.append(line).append(System.lineSeparator());
                }
            }

            // Validate written and read content
            String expectedText = originalText.replace(
                    "\n", System.lineSeparator()
            );

            if (!readText.toString().equals(expectedText)) {
                throw new IOException("Character stream validation failed!");
            }

            // TODO 21.3: Output confirmation results
            System.out.println("=== DAY 21: CHARACTER STREAMS — BUFFEREDREADER & BUFFEREDWRITER ===");
            System.out.println("Execution Completed Successfully.");

        } catch (IOException e) {
            System.out.println("Execution Failed: " + e.getMessage());
        }
    }
}
