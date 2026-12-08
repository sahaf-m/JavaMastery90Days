
package edu.haramaya.cosc3053.day22;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day22Engine {

    // Serializable class
    static class Student implements Serializable {

        private static final long serialVersionUID = 1L;

        private String studentId;
        private String name;

        // This field will NOT be serialized
        private transient String sessionToken;

        public Student(String studentId, String name, String sessionToken) {
            this.studentId = studentId;
            this.name = name;
            this.sessionToken = sessionToken;
        }

        public String getStudentId() {
            return studentId;
        }

        public String getName() {
            return name;
        }

        public String getSessionToken() {
            return sessionToken;
        }
    }

    public static void main(String[] args) {

        // TODO 22.1: Initialize core components
        Path directory = Path.of("day22_data");
        Path file = directory.resolve("student.ser");

        Student originalStudent =
                new Student("CS001", "William", "TOKEN123");

        try {
            Files.createDirectories(directory);

            // TODO 22.2: Serialize the object
            try (ObjectOutputStream output =
                         new ObjectOutputStream(
                                 new FileOutputStream(file.toFile()))) {

                output.writeObject(originalStudent);
            }

            // Deserialize the object
            Student restoredStudent;

            try (ObjectInputStream input =
                         new ObjectInputStream(
                                 new FileInputStream(file.toFile()))) {

                restoredStudent = (Student) input.readObject();
            }

            // Validate serialized data
            if (!originalStudent.getStudentId()
                    .equals(restoredStudent.getStudentId())) {
                throw new IOException("Student ID validation failed!");
            }

            if (!originalStudent.getName()
                    .equals(restoredStudent.getName())) {
                throw new IOException("Student name validation failed!");
            }

            // Validate transient field
            if (restoredStudent.getSessionToken() != null) {
                throw new IOException("Transient field validation failed!");
            }

            // TODO 22.3: Output confirmation results
            System.out.println("=== DAY 22: OBJECT SERIALIZATION & TRANSIENCE ===");
            System.out.println("Execution Completed Successfully.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Execution Failed: " + e.getMessage());
        }
    }
}
