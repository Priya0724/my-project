package service;

import model.Student;
import model.Course;
import model.CourseGrade;
import model.AttendanceRecord;
import java.util.*;
import java.util.stream.Collectors;

public class DataManager {
    private Map<String, Student> students;
    private Map<String, Course> courses;
    private static DataManager instance;

    private DataManager() {
        this.students = new HashMap<>();
        this.courses = new HashMap<>();
        initializeSampleData();
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    private void initializeSampleData() {
        // Initialize sample courses
        courses.put("CS101", new Course("CS101", "Introduction to Programming", "Computer Science", 4, 1));
        courses.put("MATH101", new Course("MATH101", "Calculus I", "Mathematics", 3, 1));
        courses.put("PHY101", new Course("PHY101", "Physics I", "Physics", 4, 1));
        courses.put("CS201", new Course("CS201", "Data Structures", "Computer Science", 4, 2));
        
        // Initialize sample students
        Student student1 = new Student("S001", "John Doe", "john@university.edu", "Computer Science", 2);
        Student student2 = new Student("S002", "Jane Smith", "jane@university.edu", "Computer Science", 2);
        Student student3 = new Student("S003", "Bob Johnson", "bob@university.edu", "Mathematics", 1);
        
        // Add grades
        student1.addGrade(new CourseGrade(courses.get("CS101"), 85));
        student1.addGrade(new CourseGrade(courses.get("MATH101"), 92));
        student1.addGrade(new CourseGrade(courses.get("PHY101"), 78));
        
        student2.addGrade(new CourseGrade(courses.get("CS101"), 92));
        student2.addGrade(new CourseGrade(courses.get("MATH101"), 88));
        student2.addGrade(new CourseGrade(courses.get("PHY101"), 95));
        
        student3.addGrade(new CourseGrade(courses.get("CS101"), 65));
        student3.addGrade(new CourseGrade(courses.get("MATH101"), 72));
        
        // Add attendance
        student1.getAttendance().markAttendance("CS101", true);
        student1.getAttendance().markAttendance("CS101", true);
        student1.getAttendance().markAttendance("CS101", false);
        
        students.put(student1.getStudentId(), student1);
        students.put(student2.getStudentId(), student2);
        students.put(student3.getStudentId(), student3);
    }

    // Student management methods
    public void addStudent(Student student) {
        students.put(student.getStudentId(), student);
    }

    public Student getStudent(String studentId) {
        return students.get(studentId);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // Course management methods
    public void addCourse(Course course) {
        courses.put(course.getCourseCode(), course);
    }

    public Course getCourse(String courseCode) {
        return courses.get(courseCode);
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    // Analytics methods
    public List<Student> getStudentsByDepartment(String department) {
        return students.values().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public List<Student> getAtRiskStudents(double gpaThreshold, double attendanceThreshold) {
        return students.values().stream()
                .filter(s -> s.calculateGPA() < gpaThreshold || 
                           s.getAttendance().getOverallAttendance() < attendanceThreshold)
                .collect(Collectors.toList());
    }
}