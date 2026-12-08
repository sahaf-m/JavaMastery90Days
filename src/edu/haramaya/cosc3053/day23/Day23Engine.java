
package edu.haramaya.cosc3053.day23;

public class Day23Engine {

    // Custom resource implementing AutoCloseable
    static class ManagedResource implements AutoCloseable {

        private boolean closed = false;
        private boolean taskCompleted = false;

        public void performTask() {

            if (closed) {
                throw new IllegalStateException(
                        "Resource is already closed!"
                );
            }

            taskCompleted = true;
        }

        public boolean isClosed() {
            return closed;
        }

        public boolean isTaskCompleted() {
            return taskCompleted;
        }

        // Automatically called by try-with-resources
        @Override
        public void close() {
            closed = true;
        }
    }

    public static void main(String[] args) {

        // TODO 23.1: Initialize core components
        ManagedResource resource = new ManagedResource();

        try {
            // TODO 23.2: Execute task using try-with-resources
            try (ManagedResource managedResource = resource) {

                managedResource.performTask();

            } // close() is automatically called here

            // Validate task execution
            if (!resource.isTaskCompleted()) {
                throw new IllegalStateException(
                        "Task was not completed!"
                );
            }

            // Validate automatic resource closing
            if (!resource.isClosed()) {
                throw new IllegalStateException(
                        "Resource was not closed!"
                );
            }

            // TODO 23.3: Output confirmation results
            System.out.println(
                    "=== DAY 23: TRY-WITH-RESOURCES & AUTOCLOSEABLE RESOURCE SAFETY ==="
            );
            System.out.println("Execution Completed Successfully.");

        } catch (Exception e) {
            System.out.println("Execution Failed: " + e.getMessage());
        }
    }
}
