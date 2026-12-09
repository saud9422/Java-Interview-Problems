package Interface;

import java.util.function.Consumer;
import java.util.function.Supplier;

//Question 4: Supplier – Generate employee details
//Problem statement:
//
//Create an Employee class with the following properties:
//- id
//- name
//- salary
//Using Supplier<Employee>, generate and return a new Employee object.
//
//Requirements:
//1. Create a Supplier<Employee>.
//2. Inside the Supplier, create and return an Employee object.
//3. Use the get() method to retrieve the Employee.
//4. Print the employee details.

public class getEmployee {
    public static void main(String[] args) {
        getEmployee.getDefaultEmployee();
    }

    public static void getDefaultEmployee(){
        Supplier<Employee> supplier = ()-> {return new Employee(1,"Aman",30000);};

        Consumer<Employee> printEmployee = emp -> System.out.println(emp.id+" "+emp.name+" "+emp.salary);

        Employee employee = supplier.get();
        printEmployee.accept(employee);
    }
}
