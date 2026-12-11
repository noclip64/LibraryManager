package com.library.model;

public class Magazine extends LibraryItem {
    private String issueNumber;

    public Magazine(int id, String title, int year, String issueNumber) {
        super(id, title, year);
        setIssueNumber(issueNumber);
    }

    public String getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(String issueNumber) {
        if (issueNumber != null && !issueNumber.trim().isEmpty()) {
            this.issueNumber = issueNumber;
        }
    }

    @Override
    public String getDetails() {
        return "Issue #" + issueNumber;
    }
}
