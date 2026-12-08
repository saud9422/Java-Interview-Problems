package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
//Calculate the square of each number using Function and Stream API.
public class FindSquare {
    public static void main(String[]args){
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> result = FindSquare.findSquare(list);
        System.out.println(result);
    }

    public static List<Integer> findSquare(List<Integer> list){
        Function<Integer, Integer> square = num-> num*num;
        return list.stream().map(square).collect(Collectors.toList());
    }
}
