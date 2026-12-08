
import java.util.Scanner;

class EmployeeSalary {

    class Employee {

        private int employeeId;
        private String employeeName;
        private double basicSalary;
        private int performanceRating;

        public Employee(int employeeId, String employeeName,
                double basicSalary, int performanceRating) {

            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.basicSalary = basicSalary;
            this.performanceRating = performanceRating;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getEmployeeName() {
            return employeeName;
        }

        public double getBasicSalary() {
            return basicSalary;
        }

        public int getPerformanceRating() {
            return performanceRating;
        }

        public void setEmployeeId(int employeeId) {
            this.employeeId = employeeId;
        }

        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }

        public void setBasicSalary(double basicSalary) {
            this.basicSalary = basicSalary;
        }

        public void setPerformanceRating(int performanceRating) {
            this.performanceRating = performanceRating;
        }

        public double calculateBonus() {

            switch (performanceRating) {
                case 5:
                    return basicSalary * 0.20;
                case 4:
                    return basicSalary * 0.15;
                case 3:
                    return basicSalary * 0.10;
                case 2:
                    return basicSalary * 0.05;
                case 1:
                    return 0;
                default:
                    throw new IllegalArgumentException("Invalid Rating");
            }
        }

        public double finalSalary() {
            return basicSalary + calculateBonus();
        }

        public void displayDetails() {

            System.out.println("Employee ID: " + employeeId);
            System.out.println("Employee Name: " + employeeName);
            System.out.println("Basic Salary: " + basicSalary);
            System.out.println("Performance Rating: " + performanceRating);
            System.out.println("Bonus: " + calculateBonus());
            System.out.println("Final Salary: " + finalSalary());
        }
    }

    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        // int employeeId = sc.nextInt();
        // sc.nextLine();

        // String employeeName = sc.nextLine();

        // double basicSalary = sc.nextDouble();
        // int performanceRating = sc.nextInt();

        // if class ko static nahi krna to phle outer class ko object banao
        EmployeeSalary obj = new EmployeeSalary();

        Employee emp1 = obj.new Employee(101, "ashish", 30000, 5);
        // Employee emp2 = new Employee(102, "AMAN", 50000, 3);
        // //Employee emp1 = new Employee(
        // employeeId, employeeName, basicSalary, performanceRating);
        // //Employee emp2 = new Employee(
        // employeeId, employeeName, basicSalary, performanceRating);

        emp1.displayDetails();
        // emp2.displayDetails();

        // sc.close();
    }
}
