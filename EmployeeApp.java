package com.example.employeelog;

import java.util.*;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("----- EMPLOYEE LOG SYSTEM -----");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee by ID");
            System.out.println("3. View All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Salary: ");
                    double sal = sc.nextDouble();

                    dao.addEmployee(new Employee(name, email, dept, sal));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    System.out.println(dao.getEmployee(sc.nextInt()));
                    break;

                case 3:
                    dao.getAllEmployees().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("New Name: ");
                    name = sc.nextLine();
                    System.out.print("New Email: ");
                    email = sc.nextLine();
                    System.out.print("New Dept: ");
                    dept = sc.nextLine();
                    System.out.print("New Salary: ");
                    sal = sc.nextDouble();
                    dao.updateEmployee(new Employee(id, name, email, dept, sal));
                    break;

                case 5:
                    System.out.print("ID to delete: ");
                    dao.deleteEmployee(sc.nextInt());
                    break;
            }
        }
    }
}
