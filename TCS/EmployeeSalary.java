
// import java.util.Scanner;

// class EmployeeSalary {

//     class Employee {

//         private int employeeId;
//         private String employeeName;
//         private double basicSalary;
//         private int performanceRating;

//         public Employee(int employeeId, String employeeName,
//                 double basicSalary, int performanceRating) {

//             this.employeeId = employeeId;
//             this.employeeName = employeeName;
//             this.basicSalary = basicSalary;
//             this.performanceRating = performanceRating;
//         }

//         public int getEmployeeId() {
//             return employeeId;
//         }

//         public String getEmployeeName() {
//             return employeeName;
//         }

//         public double getBasicSalary() {
//             return basicSalary;
//         }

//         public int getPerformanceRating() {
//             return performanceRating;
//         }

//         public void setEmployeeId(int employeeId) {
//             this.employeeId = employeeId;
//         }

//         public void setEmployeeName(String employeeName) {
//             this.employeeName = employeeName;
//         }

//         public void setBasicSalary(double basicSalary) {
//             this.basicSalary = basicSalary;
//         }

//         public void setPerformanceRating(int performanceRating) {
//             this.performanceRating = performanceRating;
//         }

//         public double calculateBonus() {

//             switch (performanceRating) {
//                 case 5:
//                     return basicSalary * 0.20;
//                 case 4:
//                     return basicSalary * 0.15;
//                 case 3:
//                     return basicSalary * 0.10;
//                 case 2:
//                     return basicSalary * 0.05;
//                 case 1:
//                     return 0;
//                 default:
//                     throw new IllegalArgumentException("Invalid Rating");
//             }
//         }

//         public double finalSalary() {
//             return basicSalary + calculateBonus();
//         }

//         public void displayDetails() {

//             System.out.println("Employee ID: " + employeeId);
//             System.out.println("Employee Name: " + employeeName);
//             System.out.println("Basic Salary: " + basicSalary);
//             System.out.println("Performance Rating: " + performanceRating);
//             System.out.println("Bonus: " + calculateBonus());
//             System.out.println("Final Salary: " + finalSalary());
//         }
//     }

//     public static void main(String[] args) {

//         // Scanner sc = new Scanner(System.in);

//         // int employeeId = sc.nextInt();
//         // sc.nextLine();

//         // String employeeName = sc.nextLine();

//         // double basicSalary = sc.nextDouble();
//         // int performanceRating = sc.nextInt();

//         // if class ko static nahi krna to phle outer class ko object banao
//         EmployeeSalary obj = new EmployeeSalary();

//         Employee emp1 = obj.new Employee(101, "ashish", 30000, 5);
//         // Employee emp2 = new Employee(102, "AMAN", 50000, 3);
//         // //Employee emp1 = new Employee(
//         // employeeId, employeeName, basicSalary, performanceRating);
//         // //Employee emp2 = new Employee(
//         // employeeId, employeeName, basicSalary, performanceRating);

//         emp1.displayDetails();
//         // emp2.displayDetails();

//         // sc.close();
//     }
// }

/*
Problem 2 — Employee and Manager Salary System

Extend your previous program.

Create:
1. Parent class: Employee
2. Child class: Manager

Employee class
Attributes:
- employeeId
- employeeName
- basicSalary
Methods:
- Constructor
- calculateBonus() → 10% of basic salary
- displayDetails()


Manager class
Additional attribute:

- teamSize

Requirements:
- Extend Employee.
- Use super() to initialize parent attributes.
- Override calculateBonus().
- Manager bonus = 20% of basic salary.
Main method
Write:
Employee emp1 = new Employee(101, "Ashish", 30000);

Employee emp2 = new Manager(102, "Rahul", 50000, 10);

System.out.println(emp1.calculateBonus());
System.out.println(emp2.calculateBonus());


Expected output:
3000.0
10000.0

*/

class EmployeeSalary {

    static class Employee {
        private int employeeId;
        private String employeeName;
        private double basicSalary;

        public Employee(int employeeId, String employeeName, double basicSalary) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.basicSalary = basicSalary;
        }

        // getter
        public int getEmployeeId() {
            return this.employeeId;

        }

        public String getEmployeeName() {
            return this.employeeName;
        }

        public double getBasicSalary() {
            return this.basicSalary;
        }

        // setter
        public void setEmployeeId(int employeeId) {
            this.employeeId = employeeId;

        }

        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }

        public void setBasicSalary(double basicSalary) {
            this.basicSalary = basicSalary;
        }

        public double calculateBonus() {
            return basicSalary * 0.10;
        }

        public void displayDetails() {
            System.out.println(calculateBonus());
        }
    }

    static class Manager extends Employee {
        private int teamSize;

        public Manager(int employeeId, String employeeName, double basicSalary, int teamSize) {
            super(employeeId, employeeName, basicSalary);
            this.teamSize = teamSize;
        }

        // setter
        public void setTeamSize(int teamsize) {
            this.teamSize = teamsize;
        }

        @Override
        public double calculateBonus() {
            return getBasicSalary() * 0.20;
        }

        public void displayDetails() {
            System.out.println(calculateBonus());
        }

    }

    public static void main(String[] args) {
        Employee emp1 = new Employee(101, "Ashish", 30000);

        Employee emp2 = new Manager(102, "Rahul", 50000, 10);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}