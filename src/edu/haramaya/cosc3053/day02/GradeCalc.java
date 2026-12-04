
package edu.haramaya.cosc3053.day02;

import java.util.Scanner;

class GradeCalc {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double mark = -1.0;

        // TODO 2.1: Validate exam mark
        do {
            System.out.print("Enter exam mark [0-100]: ");
            mark = scanner.nextDouble();

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid Score! Try again.");
            }

        } while (mark < 0 || mark > 100);

        // TODO 2.2: Calculate letter grade
        char letterGrade;

        if (mark >= 90) {
            letterGrade = 'A';
        }
        else if (mark >= 80) {
            letterGrade = 'B';
        }
        else if (mark >= 70) {
            letterGrade = 'C';
        }
        else if (mark >= 60) {
            letterGrade = 'D';
        }
        else {
            letterGrade = 'F';
        }

        // TODO 2.3: Assign remark
        String remark = switch (letterGrade) {
            case 'A' -> "Distinction";
            case 'B' -> "Very Good";
            case 'C' -> "Good";
            case 'D' -> "Satisfactory";
            default -> "Needs Improvement";
        };

        // TODO 2.4: Display results
        System.out.println("--------------------------------");
        System.out.println("Exam Mark Score : " + mark);
        System.out.println("Letter Grade    : " + letterGrade);
        System.out.println("Academic Status : " +
                (mark >= 50 ? "PASSED" : "FAILED"));
        System.out.println("Remark          : " + remark);
        System.out.println("--------------------------------");

        scanner.close();
    }
}
