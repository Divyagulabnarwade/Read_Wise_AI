package com.readwiseai.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity
public class ReadingAttempt {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser student;
 @ManyToOne(optional=false) private Passage passage;
 @Column(length=5000) private String transcript;
 private double matchPercent; private int matchedWords; private int totalWords; private LocalDateTime createdAt=LocalDateTime.now();
 public ReadingAttempt(){} public ReadingAttempt(AppUser s,Passage p,String t,double m,int mw,int tw){student=s;passage=p;transcript=t;matchPercent=m;matchedWords=mw;totalWords=tw;}
 public Long getId(){return id;} public AppUser getStudent(){return student;} public Passage getPassage(){return passage;}
 public String getTranscript(){return transcript;} public double getMatchPercent(){return matchPercent;} public int getMatchedWords(){return matchedWords;}
 public int getTotalWords(){return totalWords;} public LocalDateTime getCreatedAt(){return createdAt;}
}