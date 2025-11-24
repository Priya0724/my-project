package model;

import java.util.HashMap;
import java.util.Map;

public class AttendanceRecord {
    private String studentId;
    private Map<String, Integer> courseAttendance; // courseCode -> classes attended
    private Map<String, Integer> courseTotalClasses; // courseCode -> total classes

    public AttendanceRecord(String studentId) {
        this.studentId = studentId;
        this.courseAttendance = new HashMap<>();
        this.courseTotalClasses = new HashMap<>();
    }

    public void markAttendance(String courseCode, boolean present) {
        courseTotalClasses.put(courseCode, courseTotalClasses.getOrDefault(courseCode, 0) + 1);
        if (present) {
            courseAttendance.put(courseCode, courseAttendance.getOrDefault(courseCode, 0) + 1);
        }
    }

    public double getAttendancePercentage(String courseCode) {
        int attended = courseAttendance.getOrDefault(courseCode, 0);
        int total = courseTotalClasses.getOrDefault(courseCode, 0);
        return total > 0 ? (attended * 100.0) / total : 0.0;
    }

    public double getOverallAttendance() {
        int totalAttended = courseAttendance.values().stream().mapToInt(Integer::intValue).sum();
        int totalClasses = courseTotalClasses.values().stream().mapToInt(Integer::intValue).sum();
        return totalClasses > 0 ? (totalAttended * 100.0) / totalClasses : 0.0;
    }

    // Getters
    public String getStudentId() { return studentId; }
    public Map<String, Integer> getCourseAttendance() { return courseAttendance; }
    public Map<String, Integer> getCourseTotalClasses() { return courseTotalClasses; }
}