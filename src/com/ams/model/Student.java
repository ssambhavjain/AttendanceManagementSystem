package com.ams.model;
public class Student {
    private int id;
    private String name;
    private String rollNo;
    private String course;
    private int semester;
    public Student() {
    }
    public Student(String name, String rollNo, String course, int semester) {
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
        this.semester = semester;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getRollNo() {
        return rollNo;
    }
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public int getSemester() {
        return semester;
    }
    public void setSemester(int semester) {
        this.semester = semester;
    }
}