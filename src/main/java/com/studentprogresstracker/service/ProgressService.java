package com.studentprogresstracker.service;

import com.studentprogresstracker.model.*;
import java.util.*;

public class ProgressService {
    private static final Map<String,Double> WEIGHTS=Map.of("Assignment",.30,"Examination",.50,"Project",.20);
    public double average(Student s) {
        double sum=0, weights=0;
        for(var e:WEIGHTS.entrySet()) {
            double[] values=s.getAssessments().stream().filter(a->a.getCategory().equals(e.getKey())).mapToDouble(Assessment::getPercent).toArray();
            if(values.length>0){sum+=(Arrays.stream(values).average().orElse(0))*e.getValue();weights+=e.getValue();}
        }
        return weights==0?0:sum/weights;
    }
    public String grade(double score){return score>=90?"A":score>=80?"B":score>=70?"C":score>=60?"D":"F";}
    public String status(double score){return score>=75?"On Track":score>=60?"Needs Support":"At Risk";}
    public double attendanceRate(Student s){long count=s.getAttendance().values().stream().filter(v->v==AttendanceStatus.PRESENT||v==AttendanceStatus.LATE).count();return s.getAttendance().isEmpty()?0:100.0*count/s.getAttendance().size();}
}
