
package edu.haramaya.cosc3053.day09;

public class PayrollEngine {

    // Parent class
    public static abstract class Employee {

        private final String id;
        private final String name;

        public Employee(String id, String name) {

            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("Invalid employee ID");
            }

            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Invalid employee name");
            }

            this.id = id;
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public abstract double calculatePay();
    }

    // TODO 9.1: Full-time employee
    public static class FullTimeEmployee extends Employee {

        private final double monthlySalary;

        public FullTimeEmployee(
                String id, String name, double monthlySalary) {

            super(id, name);

            if (!Double.isFinite(monthlySalary)
                    || monthlySalary < 0) {
                throw new IllegalArgumentException("Invalid salary");
            }

            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculatePay() {
            return monthlySalary;
        }
    }

    // TODO 9.2: Contract employee
    public static class ContractEmployee extends Employee {

        private final double hourlyRate;
        private final double hoursWorked;

        public ContractEmployee(
                String id,
                String name,
                double hourlyRate,
                double hoursWorked) {

            super(id, name);

            if (!Double.isFinite(hourlyRate) || hourlyRate < 0
                    || !Double.isFinite(hoursWorked)
                    || hoursWorked < 0) {
                throw new IllegalArgumentException(
                        "Invalid contract payment details");
            }

            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculatePay() {
            return hourlyRate * hoursWorked;
        }
    }

    // TODO 9.3: Polymorphic payroll processor
    public static void processPayroll(Employee[] employees) {

        if (employees == null) {
            throw new IllegalArgumentException(
                    "Employee array cannot be null");
        }

        double totalPayroll = 0;

        for (Employee employee : employees) {

            if (employee == null) {
                throw new IllegalArgumentException(
                        "Employee cannot be null");
            }

            double pay = employee.calculatePay();

            System.out.println(
                    "Employee: " + employee.getName());

            System.out.println(
                    "ID: " + employee.getId());

            System.out.printf("Pay: %.2f%n", pay);

            totalPayroll += pay;

            System.out.println("--------------------");
        }

        System.out.printf(
                "Total Payroll: %.2f%n", totalPayroll);
    }

    public static void main(String[] args) {

        System.out.println(
                "Day 09 Payroll Hierarchy Challenge");
    }
}
