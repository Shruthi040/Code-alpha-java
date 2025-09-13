import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private ArrayList<Integer> marks;

    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public void addMark(int mark) {
        marks.add(mark);
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0.0;
        int sum = 0;
        for (int mark : marks) sum += mark;
        return (double) sum / marks.size();
    }

    public int getHighest() {
        int highest = Integer.MIN_VALUE;
        for (int mark : marks) {
            if (mark > highest) highest = mark;
        }
        return highest;
    }

    public int getLowest() {
        int lowest = Integer.MAX_VALUE;
        for (int mark : marks) {
            if (mark < lowest) lowest = mark;
        }
        return lowest;
    }

    public String getName() {
        return name;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: - StudentGradeTracker.java:50");
        int studentCount = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nEnter student name: - StudentGradeTracker.java:55");
            String name = sc.nextLine();
            Student student = new Student(name);

            System.out.print("Enter number of subjects for - StudentGradeTracker.java:59" + name + ": ");
            int subjectCount = sc.nextInt();

            for (int j = 0; j < subjectCount; j++) {
                System.out.print("Enter mark for subject - StudentGradeTracker.java:63" + (j + 1) + ": ");
                int mark = sc.nextInt();
                student.addMark(mark);
            }
            sc.nextLine(); // clear buffer
            students.add(student);
        }

        System.out.println("\n=== Student Summary Report === - StudentGradeTracker.java:71");
        for (Student s : students) {
            System.out.println("\nStudent: - StudentGradeTracker.java:73" + s.getName());
            System.out.println("Average Score: - StudentGradeTracker.java:74" + s.getAverage());
            System.out.println("Highest Score: - StudentGradeTracker.java:75" + s.getHighest());
            System.out.println("Lowest Score: - StudentGradeTracker.java:76" + s.getLowest());
        }
        sc.close();
    }
}
