package com.klu.Skill4;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentAnno {

    private int studentId;
    private String name;
    private String course;
    private int year;

    // Constructor Injection
    public StudentAnno(
            @Value("32661") int studentId,
            @Value("tanmayi") String name) {

        this.studentId = studentId;
        this.name = name;
    }

    // Setter Injection
    @Value("FSAD")
    public void setCourse(String course) {
        this.course = course;
    }

    @Value("2026")
    public void setYear(int year) {
        this.year = year;
    }

    public void display() {
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}