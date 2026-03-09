import java.util.*;
import java.util.stream.*;

 class UppercaseStrings {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asemai","Amina","Aman","Akyl","Abdulla","Meerim");

        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upper);
    }
}