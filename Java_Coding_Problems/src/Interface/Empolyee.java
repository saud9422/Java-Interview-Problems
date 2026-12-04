package Interface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Empolyee {
    int id;
    String name;
    int salary;

    public Empolyee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public static void main(String[] args) {
        Empolyee obj = new Empolyee(1, "rahul", 40000);
        Empolyee obj1 = new Empolyee(2, "akash", 30000);
        Empolyee obj3 = new Empolyee(3, "ravi", 50000);
        Empolyee obj4 = new Empolyee(4, "tahir", 60000);
        List<Empolyee> list = new ArrayList<>();
        list.add(obj);
        list.add(obj1);
        list.add(obj3);
        list.add(obj4);
       List<Empolyee > list1 = Empolyee.findHighest(list);
        list1.forEach(empolyee -> {
            System.out.println(empolyee.getId() + " " + empolyee.getName() + " " + empolyee.getSalary());
        });
    }

    public static List<Empolyee> findHighest(List<Empolyee> list) {
        Predicate<Empolyee> isHighest = empolyee -> empolyee.salary > 40000;

        return list.stream().filter(isHighest).collect(Collectors.toList());
    }
}