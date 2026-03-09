import java.util.*;
import java.util.stream.*;

 class SortDescending {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(4, 64, 2, 8, 51);
        List<Integer> sorted = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(sorted);
    }
}