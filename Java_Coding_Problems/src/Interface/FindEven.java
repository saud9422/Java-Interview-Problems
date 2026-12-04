package Interface;//Problem 1: Filter Even Numbers Using Predicate

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class FindEven
{
    static void main() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println(FindEven.findEven(list));
    }
    public static List<Integer> findEven(List<Integer> arr) {
        Predicate<Integer> isEven = num -> num%2==0;
        return arr.stream().filter(isEven).toList();
    }
}
