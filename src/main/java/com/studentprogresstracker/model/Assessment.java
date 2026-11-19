package com.studentprogresstracker.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class Assessment implements Serializable {
    private static final long serialVersionUID=1L;
    private final String id=UUID.randomUUID().toString();
    private final String title, category;
    private final double score, maximum;
    private final LocalDate date;
    public Assessment(String title,String category,double score,double maximum,LocalDate date) {
        if(title==null||title.isBlank()) throw new IllegalArgumentException("Title is required.");
        if(score<0||maximum<=0||score>maximum) throw new IllegalArgumentException("Score must be between 0 and the maximum.");
        this.title=title.trim(); this.category=category; this.score=score; this.maximum=maximum; this.date=date;
    }
    public String getId(){return id;} public String getTitle(){return title;} public String getCategory(){return category;}
    public double getScore(){return score;} public double getMaximum(){return maximum;} public LocalDate getDate(){return date;}
    public double getPercent(){return score/maximum*100;}
}
