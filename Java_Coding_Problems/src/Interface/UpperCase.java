package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;


//Problem 1: Convert Names to Uppercase
//Given a list of names, use the Function functional interface and Stream API to convert all names into uppercase.

public class UpperCase {
   public static void main(String[] args) {
       List<String> list = Arrays.asList("Hello", "World");
        UpperCase.upperCase(list);
   }
   public static void upperCase(List<String> list) {
       Function<String, String> upper = s->{
           return s.toUpperCase();
       };

       List upperList = list.stream().map(upper).toList();

       System.out.println(upperList);
   }

}
