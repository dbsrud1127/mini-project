package com.project.model;

public class Book {
    protected int id;       
    protected String title; 

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public void changeTitle(String newTitle) {
        this.title = newTitle;
    }

    public int getId() { return id; }
    public String getInformation() { return "ID: " + id + " | 제목: " + title; }
    public String toFileString() { return "일반도서," + id + "," + title; }
}