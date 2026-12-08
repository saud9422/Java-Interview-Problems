package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

//Find the length of each string using Function and Stream API.
public class FindLength {
    public static void main(String [] args){
        List<String> list = Arrays.asList("Hello", "Wrd", "ello", "d");
        FindLength.findLenght(list);
    }
    public static void findLenght(List<String> list){
        Function<String, Integer> function = String::length;
        List<Integer> result = list.stream().map(function).toList();
        System.out.println(result);
    }

}
