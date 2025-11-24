package model;

public class CourseGrade {
    private Course course;
    private double marks;
    private String grade;
    private double gradePoint;

    public CourseGrade(Course course, double marks) {
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 90) {
            grade = "A+";
            gradePoint = 4.0;
        } else if (marks >= 80) {
            grade = "A";
            gradePoint = 3.5;
        } else if (marks >= 70) {
            grade = "B";
            gradePoint = 3.0;
        } else if (marks >= 60) {
            grade = "C";
            gradePoint = 2.5;
        } else if (marks >= 50) {
            grade = "D";
            gradePoint = 2.0;
        } else {
            grade = "F";
            gradePoint = 0.0;
        }
    }

    // Getters
    public Course getCourse() { return course; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }
    public double getGradePoint() { return gradePoint; }

    @Override
    public String toString() {
        return String.format("Grade{Course: %s, Marks: %.1f, Grade: %s, Points: %.1f}", 
                course.getCourseCode(), marks, grade, gradePoint);
    }
}