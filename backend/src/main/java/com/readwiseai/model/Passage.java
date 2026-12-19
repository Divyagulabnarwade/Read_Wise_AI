package com.readwiseai.model;
import jakarta.persistence.*;
@Entity
public class Passage {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title,language,ageBand,difficulty;
 @Column(length=5000) private String content;
 public Passage(){} public Passage(String t,String l,String a,String d,String c){title=t;language=l;ageBand=a;difficulty=d;content=c;}
 public Long getId(){return id;} public String getTitle(){return title;} public String getLanguage(){return language;}
 public String getAgeBand(){return ageBand;} public String getDifficulty(){return difficulty;} public String getContent(){return content;}
}