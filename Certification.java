package com.example;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private String id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        this.id = "CERT-001";
        this.name = "Java Spring Fundamentals";
        this.dateOfCompletion = "2026-03-16";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", dateOfCompletion='" + dateOfCompletion + '\'' +
                '}';
    }
}
