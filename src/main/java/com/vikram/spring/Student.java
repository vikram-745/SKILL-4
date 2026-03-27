package com.vikram.spring;

import javax.persistence.*;

@Entity
@Table(name="student")
public class Student {

@Id
private int studentId;

private String name;
private String course;
private int year;

public Student(){}

public Student(int studentId,String name,String course,int year){
this.studentId=studentId;
this.name=name;
this.course=course;
this.year=year;
}

public void display(){
System.out.println("Student ID : "+studentId);
System.out.println("Name : "+name);
System.out.println("Course : "+course);
System.out.println("Year : "+year);
}
}