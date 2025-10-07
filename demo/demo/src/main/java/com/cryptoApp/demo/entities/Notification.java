package com.cryptoApp.demo.entities;

import jakarta.persistence.*;

import java.util.Random;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    private String text;

    public Notification() {}

    public Notification(String text) {
        this.text = text;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}