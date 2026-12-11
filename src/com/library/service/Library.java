package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.Locale;

public class Library {
    private ArrayList<LibraryItem> items;

    public Library() {
        this.items = new ArrayList<>();
    }

    public void add(LibraryItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean update(int id, LibraryItem updatedItem) {
        if (updatedItem == null) {
            return false;
        }

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.set(i, updatedItem);
                return true;
            }
        }
        return false;
    }

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        if (keyword == null || keyword.isEmpty()) {
            return getAll();
        }

        String searchText = keyword.trim().toLowerCase();
        for (LibraryItem item : items) {
            boolean matchesTitle = item.getTitle() != null && item.getTitle().toLowerCase().contains(searchText);
            boolean matchesDetails = item.getDetails() != null && item.getDetails().toLowerCase().contains(searchText);

            if (matchesTitle || matchesDetails) {
                results.add(item);
            }
        }
        return results;
    }
}
