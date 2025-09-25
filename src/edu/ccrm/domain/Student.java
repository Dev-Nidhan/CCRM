package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String regNo;
    private boolean active;
    private List<Course> enrolledCourses;

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.active = true;
        this.enrolledCourses = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
    }

    @Override
    public String toString() {
        return regNo + " - " + fullName + " (" + (active ? "Active" : "Inactive") + ")";
    }
}
