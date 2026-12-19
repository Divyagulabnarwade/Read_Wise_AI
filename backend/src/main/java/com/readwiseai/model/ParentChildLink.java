package com.readwiseai.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class ParentChildLink {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser parent;
 @ManyToOne(optional=false) private AppUser child;
 @Column(nullable=false) private String status="PENDING";
 private LocalDateTime createdAt=LocalDateTime.now();
 public ParentChildLink(){} public ParentChildLink(AppUser p,AppUser c){parent=p;child=c;}
 public Long getId(){return id;} public AppUser getParent(){return parent;} public AppUser getChild(){return child;} public String getStatus(){return status;} public void setStatus(String s){status=s;} public LocalDateTime getCreatedAt(){return createdAt;}
}
