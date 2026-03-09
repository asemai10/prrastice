import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    double gpa;
    Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }
}

 class FirstThreeStudents {
    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Asemai",3.8),
                new Student("Amina",3.6),
                new Student("Aman",3.4),
                new Student("Akyl",3.7),
                new Student("Abdulla",3.2),
                new Student("Meerim",3.9)
        );

        students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .forEach(s -> System.out.println(s.name));
    }
}