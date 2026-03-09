import java.util.*;
import java.util.stream.*;

 class EvenNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 56, 9, 12, 15, 98);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);
    }
}