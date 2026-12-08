
package edu.haramaya.cosc3053.day25;

import javafx.application.Application;
import javafx.stage.Stage;

public class Day25Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 25.1: Initialize JavaFX application

        stage.setTitle("Day 25 - JavaFX Lifecycle");

        // TODO 25.2: Execute and validate lifecycle
        if (stage == null) {
            throw new IllegalStateException("Stage was not initialized!");
        }

        // TODO 25.3: Output confirmation results
        System.out.println(
                "=== DAY 25: OPENJFX BOOTSTRAPPING & APPLICATION LIFECYCLE ==="
        );

        System.out.println("Execution Completed Successfully.");

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
