package model;

public class Course {
    private String courseCode;
    private String courseName;
    private String department;
    private int credits;
    private int semester;

    public Course(String courseCode, String courseName, String department, int credits, int semester) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.department = department;
        this.credits = credits;
        this.semester = semester;
    }

    // Getters
    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public String getDepartment() { return department; }
    public int getCredits() { return credits; }
    public int getSemester() { return semester; }

    @Override
    public String toString() {
        return String.format("Course{Code: %s, Name: %s, Credits: %d}", 
                courseCode, courseName, credits);
    }
}