import java.util.*;
import java.util.stream.*;
class JoinStrings {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asemai","Aman","Akyl","Abdulla","Meerim");
        String result = names.stream()
                .collect(Collectors.joining(", "));
        System.out.println(result);
    }
}