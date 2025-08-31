package studenttracker.service;

import java.util.ArrayList;
import studenttracker.model.Student;

public class GradeManager {
    private ArrayList<Student> students;

    public GradeManager() {
        students = new ArrayList<>();
    }

    public void addStudent(String name, int grade) {
        students.add(new Student(name, grade));
    }

    public ArrayList<Student> getStudents() { 
        return students; 
    }

    public double calculateAverage() {
        if (students.isEmpty()) return 0;
        int sum = 0;
        for (Student s : students) sum += s.getGrade();
        return (double) sum / students.size();
    }

    public int getHighestGrade() {
        return students.stream().mapToInt(Student::getGrade).max().orElse(0);
    }

    public int getLowestGrade() {
        return students.stream().mapToInt(Student::getGrade).min().orElse(0);
    }
}
