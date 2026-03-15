package Lab07;

class Course {
    String courseName;

    Course(String courseName) { this.courseName = courseName; }

    public double calculateGrade(int assignments, int exams) {
        return 0;
    }
}
class ProgrammingCourse extends Course {
    ProgrammingCourse(String name) { super(name); }

    @Override
    public double calculateGrade(int assignments, int exams) {
        // 60% exams, 40% assignments
        return (exams * 0.60) + (assignments * 0.40);
    }
}
class MathematicsCourse extends Course {
    MathematicsCourse(String name) { super(name); }

    @Override
    public double calculateGrade(int assignments, int exams) {
        // 80% exams, 20% assignments (exam-heavy)
        return (exams * 0.80) + (assignments * 0.20);
    }
}
class DesignCourse extends Course {
    DesignCourse(String name) { super(name); }

    @Override
    public double calculateGrade(int assignments, int exams) {
        // 30% exams, 70% assignments (project-heavy)
        return (exams * 0.30) + (assignments * 0.70);
    }
}
public class CourseDemo {
    public static void main(String[] args) {
        Course[] courses = {
                new ProgrammingCourse("OOP in Java"),
                new MathematicsCourse("Calculus II"),
                new DesignCourse("UI/UX Design")
        };

        int assignments = 75, exams = 85;
        System.out.printf("Scores — Assignments: %d,  Exams: %d%n%n", assignments, exams);

        for (Course c : courses) {
            System.out.printf("%-20s → Grade: %.1f%%%n",
                    c.courseName, c.calculateGrade(assignments, exams));
        }
    }
}