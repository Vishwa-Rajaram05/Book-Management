package com.project.books.request;

public class BookRequest {

    private String title;

    private String author;

    private String genre;

    private long publishedYear;

    private long rating;


    public BookRequest(long publishedYear, long rating, String genre, String author, String title) {
        this.publishedYear = publishedYear;
        this.rating = rating;
        this.genre = genre;
        this.author = author;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public long getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public long getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}
