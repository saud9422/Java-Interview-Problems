package Interface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
//Question 5: Combine Predicate, Consumer and Supplier
//Problem statement:
//
//Create an Employee class with the following properties:
//- id
//- name
//- salary
//Create a list of 5 employees.
//
//Perform the following operations:
//1. Predicate: Filter employees whose salary is greater than ₹30,000.
//2. Consumer: Print the details of the filtered employees, with their names in uppercase.
//3. Supplier: Generate a default employee with ID 101, name Guest, and salary 25000.

public class Question5 {
  public static void main(String[] args) {
    List<Employee> employees = Arrays.asList(
            new Employee(1, "Rahul", 25000),
            new Employee(2, "Amit", 45000),
            new Employee(3, "Priya", 50000),
            new Employee(4, "Ravi", 20000),
            new Employee(5, "Harsha", 35000)
    );

    // 1. Predicate: Filter salary greater than 30000
    Predicate<Employee> salaryCheck =
            emp -> emp.getSalary() > 30000;

    // 2. Consumer: Print employee details
    Consumer<Employee> printEmployee = emp -> {
        System.out.println(
                "ID: " + emp.getId() +
                        ", Name: " + emp.getName().toUpperCase() +
                        ", Salary: " + emp.getSalary()
        );
    };

        System.out.println("Filtered Employees:");

        employees.stream()
                .filter(salaryCheck)
                .forEach(printEmployee);

    // 3. Supplier: Generate default employee
    Supplier<Employee> defaultEmployee =
            () -> new Employee(101, "Guest", 25000);

    Employee guest = defaultEmployee.get();

        System.out.println("\nDefault Employee:");

        printEmployee.accept(guest);
}
}
