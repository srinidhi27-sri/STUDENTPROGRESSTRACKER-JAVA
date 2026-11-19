package com.studentprogresstracker.model;

import java.time.LocalDate;
import java.util.*;

public class Student extends Person {
    private static final long serialVersionUID = 1L;
    private String studentNumber, gradeLevel, guardian;
    private final List<Assessment> assessments = new ArrayList<>();
    private final Map<LocalDate, AttendanceStatus> attendance = new TreeMap<>();
    public Student(String id, String name, String email, String number, String grade, String guardian) {
        super(id,name,email); setStudentNumber(number); setGradeLevel(grade); setGuardian(guardian);
    }
    public String getRoleLabel() { return "Student"; }
    @Override public String toString() { return getFullName() + "  ·  " + studentNumber; }
    public String getStudentNumber() { return studentNumber; }
    public void setStudentNumber(String v) { if(v==null||v.isBlank()) throw new IllegalArgumentException("Student number is required."); studentNumber=v.trim(); }
    public String getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(String v) { gradeLevel=(v==null||v.isBlank())?"—":v.trim(); }
    public String getGuardian() { return guardian; }
    public void setGuardian(String v) { guardian=(v==null)?"":v.trim(); }
    public List<Assessment> getAssessments() { return Collections.unmodifiableList(assessments); }
    public void addAssessment(Assessment a) { assessments.add(Objects.requireNonNull(a)); }
    public boolean removeAssessment(String id) { return assessments.removeIf(a -> a.getId().equals(id)); }
    public Map<LocalDate,AttendanceStatus> getAttendance() { return Collections.unmodifiableMap(attendance); }
    public void markAttendance(LocalDate date, AttendanceStatus status) { attendance.put(date,status); }
}
