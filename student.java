package model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String name;
    private String email;
    private String department;
    private int semester;
    private List<CourseGrade> grades;
    private AttendanceRecord attendance;

    public Student(String studentId, String name, String email, String department, int semester) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.semester = semester;
        this.grades = new ArrayList<>();
        this.attendance = new AttendanceRecord(studentId);
    }

    // Getters and setters
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public int getSemester() { return semester; }
    public List<CourseGrade> getGrades() { return grades; }
    public AttendanceRecord getAttendance() { return attendance; }

    public void addGrade(CourseGrade grade) {
        this.grades.add(grade);
    }

    public double calculateGPA() {
        if (grades.isEmpty()) return 0.0;
        
        double totalPoints = 0;
        int totalCredits = 0;
        
        for (CourseGrade grade : grades) {
            totalPoints += grade.getGradePoint() * grade.getCourse().getCredits();
            totalCredits += grade.getCourse().getCredits();
        }
        
        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }

    @Override
    public String toString() {
        return String.format("Student{ID: %s, Name: %s, Department: %s, Semester: %d, GPA: %.2f}", 
                studentId, name, department, semester, calculateGPA());
    }
}
