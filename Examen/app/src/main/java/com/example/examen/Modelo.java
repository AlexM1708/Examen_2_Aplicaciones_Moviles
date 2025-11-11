package com.example.examen;

public class Modelo {
    int image;
    String title;
    String subtitle;

    public Modelo(int image, String title, String subtitle) {
        this.image = image;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getImage() { return image; }
    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
}