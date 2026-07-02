package com.project.model;

public class NewBook extends Book {
    private int discount;

    public NewBook(int id, String title, int discount) {
        super(id, title); 
        this.discount = discount;
    }

    @Override
    public String getInformation() {
        return super.getInformation() + " | [신간] 할인율: " + discount + "%";
    }

    @Override
    public String toFileString() { 
        return "신간도서," + id + "," + title + "," + discount + "%"; 
    }
}