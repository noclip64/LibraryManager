package com.library.model;

public abstract class LibraryItem implements Borrowable {
    private int id;
    private String title;
    private int year;
    private String borrowerName;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public abstract String getDetails();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title.trim();
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 1450 && year <= 2026) {
            this.year = year;
        }
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    @Override
    public void borrow(String borrowerName) {
        if (borrowerName != null && !borrowerName.isEmpty()) {
            this.borrowerName = borrowerName.trim();
        }
    }

    @Override
    public void returnItem() {
        this.borrowerName = null;
    }

    @Override
    public boolean isBorrowed() {
        return borrowerName != null;
    }

}
