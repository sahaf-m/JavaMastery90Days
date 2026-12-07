
package edu.haramaya.cosc3053.day20;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Day20Engine {

    public static void main(String[] args) {

        // TODO 20.1: Initialize core components
        Path directory = Path.of("day20_data");
        Path sourceFile = directory.resolve("source.txt");
        Path copiedFile = directory.resolve("copied.txt");

        // TODO 20.2: Execute task logic and validate invariants
        try {
            // Create directory if it does not exist
            Files.createDirectories(directory);

            // Data to write into the source file
            String message = "Java Byte Streams - Day 20";
            byte[] originalData = message.getBytes();

            // Write bytes using FileOutputStream
            try (FileOutputStream output =
                         new FileOutputStream(sourceFile.toFile())) {

                output.write(originalData);
            }

            // Read bytes using FileInputStream
            byte[] readData;

            try (FileInputStream input =
                         new FileInputStream(sourceFile.toFile())) {

                readData = input.readAllBytes();
            }

            // Copy bytes into another file
            try (FileOutputStream output =
                         new FileOutputStream(copiedFile.toFile())) {

                output.write(readData);
            }

            // Read copied file and validate its contents
            byte[] copiedData;

            try (FileInputStream input =
                         new FileInputStream(copiedFile.toFile())) {

                copiedData = input.readAllBytes();
            }

            if (!Arrays.equals(originalData, copiedData)) {
                throw new IOException("Byte stream validation failed!");
            }

            // TODO 20.3: Output confirmation results
            System.out.println("=== DAY 20: BYTE STREAMS — FILEINPUTSTREAM & FILEOUTPUTSTREAM ===");
            System.out.println("Execution Completed Successfully.");

        } catch (IOException e) {
            System.out.println("Execution Failed: " + e.getMessage());
        }
    }
}
