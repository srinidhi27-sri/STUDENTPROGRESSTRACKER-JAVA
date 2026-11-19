package com.studentprogresstracker.util;

import com.studentprogresstracker.model.*;
import com.studentprogresstracker.service.ProgressService;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;

public final class Exporter {
    private Exporter(){}
    private static String csv(String s){return "\""+s.replace("\"","\"\"")+"\"";}
    public static void classCsv(Path path,List<Student> students,ProgressService svc)throws IOException{
        try(BufferedWriter w=Files.newBufferedWriter(path,StandardCharsets.UTF_8)){w.write("Student No,Name,Email,Grade,Average,Letter Grade,Status,Attendance %\n");for(Student s:students)w.write(String.join(",",csv(s.getStudentNumber()),csv(s.getFullName()),csv(s.getEmail()),csv(s.getGradeLevel()),String.format(java.util.Locale.US,"%.1f",svc.average(s)),svc.grade(svc.average(s)),csv(svc.status(svc.average(s))),String.format(java.util.Locale.US,"%.1f",svc.attendanceRate(s))+"%")+"\n");}
    }
    public static void report(Path path,Student s,ProgressService svc)throws IOException{
        try(BufferedWriter w=Files.newBufferedWriter(path,StandardCharsets.UTF_8)){w.write("STUDENT PROGRESS REPORT\nGenerated: "+LocalDate.now()+"\n\n");w.write("Name: "+s.getFullName()+"\nStudent number: "+s.getStudentNumber()+"\nEmail: "+s.getEmail()+"\nGrade level: "+s.getGradeLevel()+"\nOverall: "+String.format("%.1f%%",svc.average(s))+" ("+svc.grade(svc.average(s))+")\nStatus: "+svc.status(svc.average(s))+"\nAttendance: "+String.format("%.1f%%",svc.attendanceRate(s))+"\n\nASSESSMENTS\n");for(Assessment a:s.getAssessments())w.write(a.getDate()+" | "+a.getCategory()+" | "+a.getTitle()+" | "+a.getScore()+"/"+a.getMaximum()+" ("+String.format("%.1f%%",a.getPercent())+")\n");w.write("\nATTENDANCE\n");s.getAttendance().forEach((d,v)->{try{w.write(d+" | "+v+"\n");}catch(IOException e){throw new UncheckedIOException(e);}});}
    }
}
