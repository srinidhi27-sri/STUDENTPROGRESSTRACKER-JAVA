package com.studentprogresstracker;

import com.studentprogresstracker.repository.*;
import com.studentprogresstracker.model.*;
import com.studentprogresstracker.ui.DashboardFrame;
import javax.swing.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args){SwingUtilities.invokeLater(()->{
        try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}catch(Exception ignored){}
        try{
            String localAppData=System.getenv("LOCALAPPDATA");
            Path dataRoot=(localAppData==null||localAppData.isBlank())?Path.of(System.getProperty("user.home"),".student-progress-tracker"):Path.of(localAppData,"StudentProgressTracker");
            StudentRepository repo=new FileStudentRepository(dataRoot.resolve("students.dat"));
            List<Student> students=repo.load();
            if(students.isEmpty()){students=sampleData();repo.save(students);}
            new DashboardFrame(repo,students).setVisible(true);
        }catch(Exception e){JOptionPane.showMessageDialog(null,"Could not open student records.\n"+e.getMessage(),"Startup error",JOptionPane.ERROR_MESSAGE);}
    });}
    private static List<Student> sampleData(){
        String[][] rows={{"Ava Bennett","ava.bennett@example.com","ST-1001","Grade 10","Olivia Bennett"},{"Noah Carter","noah.carter@example.com","ST-1002","Grade 10","Mia Carter"},{"Sofia Patel","sofia.patel@example.com","ST-1003","Grade 11","Ravi Patel"},{"Liam Morgan","liam.morgan@example.com","ST-1004","Grade 11","Emma Morgan"},{"Isabella Chen","isabella.chen@example.com","ST-1005","Grade 12","Wei Chen"},{"Ethan Brooks","ethan.brooks@example.com","ST-1006","Grade 12","Grace Brooks"},{"Maya Shah","maya.shah@example.com","ST-1007","Grade 10","Anil Shah"},{"Lucas Reed","lucas.reed@example.com","ST-1008","Grade 11","Zoe Reed"}};
        Random r=new Random(21);List<Student> list=new ArrayList<>();int i=0;
        for(String[] x:rows){Student s=new Student(UUID.randomUUID().toString(),x[0],x[1],x[2],x[3],x[4]);double base=new double[]{91,82,68,77,95,56,73,86}[i++];for(int n=0;n<3;n++)s.addAssessment(new Assessment(new String[]{"Practice set","Unit exam","Term project"}[n],new String[]{"Assignment","Examination","Project"}[n],Math.max(0,Math.min(100,base+r.nextInt(9)-4)),100,LocalDate.now().minusDays(14-n*4)));for(int d=1;d<=12;d++)s.markAttendance(LocalDate.now().minusDays(d),r.nextInt(12)==0?AttendanceStatus.ABSENT:AttendanceStatus.PRESENT);list.add(s);}return list;
    }
}
