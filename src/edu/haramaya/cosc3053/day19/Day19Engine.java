
package edu.haramaya.cosc3053.day19;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day19Engine {

    public static void main(String[] args) {

        System.out.println("=== DAY 19: NIO.2 PATH & FILES ARCHITECTURE ===");

        try {
            // TODO 19.1: Initialize Path and Files
            Path directory = Path.of("day19_data");
            Path file = directory.resolve("library.txt");

            // Create directory
            Files.createDirectories(directory);

            // Create file if it does not exist
            if (Files.notExists(file)) {
                Files.createFile(file);
            }

            // TODO 19.2: Execute task logic
            Files.writeString(file,
                    "Java NIO.2 File Management\n");

            // Read file content
            String content = Files.readString(file);

            // Validate invariants
            if (Files.exists(file)
                    && Files.isRegularFile(file)
                    && content.contains("Java NIO.2")) {

                // TODO 19.3: Output confirmation
                System.out.println(
                        "Execution Completed Successfully.");

            } else {
                System.out.println("Execution Failed.");
            }

        } catch (IOException e) {
            System.out.println("File Operation Error: " + e.getMessage());
        }
    }
}
