
package edu.haramaya.cosc3053.day24;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day24Engine {

    public static void main(String[] args) {

        // TODO 24.1: Initialize core components
        Path directory = Path.of("day24_data");
        Path inputFile = directory.resolve("students.csv");
        Path outputFile = directory.resolve("processed_students.csv");

        try {
            Files.createDirectories(directory);

            // Create sample CSV input data
            try (BufferedWriter writer =
                         Files.newBufferedWriter(inputFile)) {

                writer.write("ID,Name,Course,Score");
                writer.newLine();

                writer.write("CS001,William,Java,85.5");
                writer.newLine();

                writer.write("CS002,John,Database,42");
                writer.newLine();

                writer.write("CS003,David,Networking,91.5");
                writer.newLine();
            }

            // TODO 24.2: Execute CSV processing logic
            int recordCount = 0;
            BigDecimal totalScore = BigDecimal.ZERO;

            try (
                    BufferedReader reader =
                            Files.newBufferedReader(inputFile);

                    BufferedWriter writer =
                            Files.newBufferedWriter(outputFile)
            ) {

                // Read CSV header
                String header = reader.readLine();

                if (!"ID,Name,Course,Score".equals(header)) {
                    throw new IOException("Invalid CSV header!");
                }

                // Write output header
                writer.write("ID,Name,Course,Score,Result");
                writer.newLine();

                String line;

                // Process records one at a time
                while ((line = reader.readLine()) != null) {

                    if (line.isBlank()) {
                        continue;
                    }

                    String[] fields = line.split(",", -1);

                    // Validate number of columns
                    if (fields.length != 4) {
                        throw new IOException(
                                "Invalid CSV record: " + line
                        );
                    }

                    String id = fields[0].trim();
                    String name = fields[1].trim();
                    String course = fields[2].trim();

                    if (id.isEmpty() || name.isEmpty()
                            || course.isEmpty()) {
                        throw new IOException(
                                "Missing field in record: " + line
                        );
                    }

                    // Validate score
                    BigDecimal score;

                    try {
                        score = new BigDecimal(fields[3].trim());
                    } catch (NumberFormatException e) {
                        throw new IOException(
                                "Invalid score in record: " + line
                        );
                    }

                    if (score.compareTo(BigDecimal.ZERO) < 0
                            || score.compareTo(new BigDecimal("100")) > 0) {
                        throw new IOException(
                                "Score must be between 0 and 100!"
                        );
                    }

                    // Determine result
                    String result = score.compareTo(
                            new BigDecimal("50")
                    ) >= 0 ? "PASS" : "FAIL";

                    // Write processed record
                    writer.write(
                            id + "," + name + "," + course
                                    + "," + score.toPlainString()
                                    + "," + result
                    );

                    writer.newLine();

                    // Update statistics
                    totalScore = totalScore.add(score);
                    recordCount++;
                }
            }

            // Validate processing results
            if (recordCount != 3) {
                throw new IOException(
                        "Unexpected number of processed records!"
                );
            }

            if (!Files.exists(outputFile)
                    || Files.size(outputFile) == 0) {
                throw new IOException(
                        "Output file was not created correctly!"
                );
            }

            BigDecimal averageScore = totalScore.divide(
                    BigDecimal.valueOf(recordCount),
                    2,
                    java.math.RoundingMode.HALF_UP
            );

            if (averageScore.compareTo(
                    new BigDecimal("73.00")) != 0) {
                throw new IOException(
                        "Average score validation failed!"
                );
            }

            // TODO 24.3: Output confirmation results
            System.out.println(
                    "=== DAY 24: FILE I/O SYNTHESIS — STREAMING CSV PROCESSOR ENGINE ==="
            );

            System.out.println("Execution Completed Successfully.");

        } catch (IOException e) {
            System.out.println(
                    "Execution Failed: " + e.getMessage()
            );
        }
    }
}
