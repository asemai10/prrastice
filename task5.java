import java.util.*;

 class MaxMin {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(4, 7, 2, 20, 6);
        int max = Collections.max(numbers);
        int min = Collections.min(numbers);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}