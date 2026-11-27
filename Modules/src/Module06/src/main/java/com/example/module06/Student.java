package com.example.module06;

public class Student {
    private int  id;
    private String name;
    private String StudentId;

    public Student(int id, String name, String studentId) {
        this.id = id;
        this.name = name;
        StudentId = studentId;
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

    public String getStudentId() {
        return StudentId;
    }

    public void setStudentId(String studentId) {
        StudentId = studentId;
    }
}
