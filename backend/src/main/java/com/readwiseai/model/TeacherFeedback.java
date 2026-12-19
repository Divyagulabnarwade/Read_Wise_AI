package com.readwiseai.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity
public class TeacherFeedback {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser teacher;
 @ManyToOne(optional=false) private AppUser student;
 @Column(length=1200) private String comment;
 private LocalDateTime createdAt=LocalDateTime.now();
 public TeacherFeedback(){} public TeacherFeedback(AppUser t,AppUser s,String c){teacher=t;student=s;comment=c;}
 public Long getId(){return id;} public AppUser getTeacher(){return teacher;} public AppUser getStudent(){return student;}
 public String getComment(){return comment;} public LocalDateTime getCreatedAt(){return createdAt;}
}