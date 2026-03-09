import java.util.*;

 class CountNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Asemai","Amina","Aman","Akyl","Abdulla","Meerim");
        long count = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();
        System.out.println("Names starting with A: " + count);
    }
}