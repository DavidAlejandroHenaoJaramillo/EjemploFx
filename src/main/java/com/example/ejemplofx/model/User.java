package com.example.ejemplofx.model;

public class User {
    private Integer age;
    private String name;
    private String course;

    public User(Integer age, String name, String course) {
        this.age = age;
        this.name = name;
        this.course = course;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
