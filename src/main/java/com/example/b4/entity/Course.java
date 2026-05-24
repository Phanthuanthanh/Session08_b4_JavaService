package com.example.b4.entity;

public class Course {

    private final Long id;
    private final String title;

    public Course(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}

