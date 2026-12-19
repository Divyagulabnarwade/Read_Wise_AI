package com.readwiseai.model;
import jakarta.persistence.*;
@Entity @Table(name="app_users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
 private Integer age;
 public AppUser() {}
 public AppUser(String n,String e,String p,Role r,Integer a){name=n;email=e;password=p;role=r;age=a;}
 public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;}
 public String getPassword(){return password;} public Role getRole(){return role;} public Integer getAge(){return age;}
 public void setName(String v){name=v;} public void setEmail(String v){email=v;} public void setPassword(String v){password=v;}
 public void setRole(Role v){role=v;} public void setAge(Integer v){age=v;}
}