
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

class Student {
    private String name;
    private String group;
    private int course;
    private ArrayList<Integer> grades;

    public Student(String name, String group, int course, ArrayList<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    public void nextCourse() {
        course++;
    }
}

public class task6_1 {

    public static void removeStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void transferStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.nextCourse();
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();

        ArrayList<Integer> grades1 = new ArrayList<>();
        grades1.add(5);
        grades1.add(4);
        grades1.add(5);

        ArrayList<Integer> grades2 = new ArrayList<>();
        grades2.add(2);
        grades2.add(3);
        grades2.add(2);

        ArrayList<Integer> grades3 = new ArrayList<>();
        grades3.add(4);
        grades3.add(4);
        grades3.add(3);

        ArrayList<Integer> grades4 = new ArrayList<>();
        grades4.add(5);
        grades4.add(5);
        grades4.add(5);

        students.add(new Student("Алексей", "Группа 1", 1, grades1));
        students.add(new Student("Мария", "Группа 1", 1, grades2));
        students.add(new Student("Иван", "Группа 2", 2, grades3));
        students.add(new Student("Анна", "Группа 2", 2, grades4));

        removeStudents(students);

        transferStudents(students);

        System.out.println("Студенты первого курса:");
        printStudents(students, 1);

        System.out.println("Студенты второго курса:");
        printStudents(students, 2);

        System.out.println("Студенты третьего курса:");
        printStudents(students, 3);
    }
}

