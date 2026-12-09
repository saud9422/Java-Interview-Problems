package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

//Question 2: Consumer – Update and print employee details
//Problem statement:
//
//Create an Employee class with the following properties:
//- id
//- name
//- salary
//Create a list of 5 employees.
//
//Using Java 8 Consumer<Employee> and Stream API:
//1. Create a Consumer that prints employee details.
//2. Create another Consumer that prints the employee's name in uppercase.
//3. Use forEach() to execute the Consumer on the employee list

public class PrintEmployee {
    public static void main(String[] args){

        List<Employee> list = Arrays.asList(
                new Employee(1,"Rashma",20000),
                new Employee(2,"Govind",23000),
                new Employee(3,"Ravi",25000));
        PrintEmployee.printDetails(list);
    }

    public static void printDetails(List<Employee> list){
        Function<Employee,String> name = emp ->emp.getName().toUpperCase();

            Consumer<Employee> printName = emp-> {System.out.println(emp.getId()+" "+name.apply(emp)+" "
            +emp.getSalary());
            };
        list.forEach(printName);
    }
    }



