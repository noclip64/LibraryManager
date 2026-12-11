package com.library.model;

public class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(int id, String title, String author, int year, String genre) {
        super(id, title, year);
        this.author = author;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author.trim();
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre != null && !genre.isEmpty()) {
            this.genre = genre.trim();
        }
    }

    @Override
    public String getDetails() {
        String base = getTitle() + " by " + author;
        if (genre != null && !genre.trim().isEmpty()) {
            return base + " [" + genre.trim() + "]";
        }
        return base;
    }
}
