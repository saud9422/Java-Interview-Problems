package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

//Convert a list of Employee objects into a list of Employee names using Function and Stream API.
public class Conversions {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee(1,"mohini",25000),
                new Employee(2,"harsha",25000),
                new Employee(3,"harsha",25000));
        Conversions.convert(list);
    }

    public static void convert(List<Employee> list)
    {
        Function<Employee,String> function = employee -> employee.getName();
        System.out.println(list.stream().map(function).toList());
    }
}

class Employee{
    Integer id;
    String name;
    Integer salary;
    public Employee(Integer id, String name, Integer salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;

    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}