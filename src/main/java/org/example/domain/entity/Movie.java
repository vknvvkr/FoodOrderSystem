package org.example.domain.entity;

public class Movie {
    private String title;
    private String genre;
    private int duration;

    public Movie(String title, String genre, int duration) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void showInfo() {
        System.out.println(title + " | " + genre
                + " | " + duration + " минут");
    }
}