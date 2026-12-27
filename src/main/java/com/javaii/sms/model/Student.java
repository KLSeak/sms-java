package com.javaii.sms.model;

public class Student {
    private String id;
    private String name;
    private String gender;
    private String course;
    private double score;

//    constructor (hav yok tov prer)
    public Student(String id, String name, String gender, String course, double score){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.course = course;
        this.score = score;
    }
//    get
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getGender(){
        return gender;
    }
    public String getCourse(){
        return course;
    }
    public double getScore(){
        return score;
    }
//    set
    public void setName (String name){
        this.name = name;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    public void setCourse(String course){
        this.course = course;
    }
    public void setScore(double score){
        this.score = score;
    }

}
