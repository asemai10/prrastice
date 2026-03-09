import java.util.*;
class Student7 {
    String name;
    double gpa;
    Student7(String name, double gpa) { this.name = name; this.gpa = gpa; }
    double getGpa() { return gpa; }
}
 class greater {
    public static void main(String[] args) {
        List<Student7> students7 = Arrays.asList(
                new Student7("Sanira", 3.8),
                new Student7("Akbar", 3.2),
                new Student7("Akyl", 3.9),
                new Student7("Catie", 3.6)
        );
        long count = students7.stream()
                .filter(s -> s.getGpa() > 3.5)
                .count();
        System.out.println("Students with GPA > 3.5: " + count);
    }
}
