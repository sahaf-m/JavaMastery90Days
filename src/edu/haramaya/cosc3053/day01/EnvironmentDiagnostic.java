
    package edu.haramaya.cosc3053.day01;

    public class EnvironmentDiagnostic {

        public static void main(String[] args) {

            System.out.println("===== JAVA ENVIRONMENT DIAGNOSTIC =====");

            System.out.println("Java Version: "
                    + System.getProperty("java.version"));

            System.out.println("Operating System: "
                    + System.getProperty("os.name"));

            System.out.println("Architecture: "
                    + System.getProperty("os.arch"));

            System.out.println("Username: "
                    + System.getProperty("user.name"));

            System.out.println("===== DIAGNOSTIC COMPLETED =====");
        }
    }

