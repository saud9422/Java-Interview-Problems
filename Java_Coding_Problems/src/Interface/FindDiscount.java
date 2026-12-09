package Interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDiscount {
    public static void main(String[] args){
        List<Double> list = Arrays.asList(1000.0,2000.0,3200.0,4000.0);

    }

    public static List<Double> findDiscount(List<Double> list){
        Function<Double, Double> discount = price->price*0.10;

        return list.stream().map(discount).collect(Collectors.toList());

    }
}
