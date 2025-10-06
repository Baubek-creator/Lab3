package com.example.lab_3.model;

public class Student {
    private long id;
    private String name;
    private String surname;
    private int examScore;
    private String mark;

    public Student() {}

    public Student(long id, String name, String surname, int examScore) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.examScore = examScore;
        this.mark = calculateMark(examScore);
    }

    private String calculateMark(int score) {
        if (score >= 90) return "A";
        if (score >= 75) return "B";
        if (score >= 60) return "C";
        if (score >= 50) return "D";
        return "F";
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public int getExamScore() { return examScore; }
    public void setExamScore(int examScore) {
        this.examScore = examScore;
        this.mark = calculateMark(examScore);
    }

    public String getMark() { return mark; }
    public void setMark(String mark) { this.mark = mark; }
}
