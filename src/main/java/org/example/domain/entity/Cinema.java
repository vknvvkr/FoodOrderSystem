package org.example.domain.entity;

import java.util.ArrayList;

public class Cinema {
    private String name;
    private Hall hall;
    private ArrayList<Movie> movies;

    public Cinema(String name, ArrayList<Movie> movies) {
        this.name = name;
        this.movies = movies;
        hall = new Hall(10);
    }

    public Hall getHall() {
        return hall;
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public void showInfo() {
        System.out.println("Кинотеатр: " + name);
    }
}