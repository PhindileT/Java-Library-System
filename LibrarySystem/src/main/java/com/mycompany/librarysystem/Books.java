
package com.mycompany.librarysystem;


public class Books {
    private String title;
    private String author;
    
    public Books(String title, String author){
        this.title = title;
        this.author = author;
    
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    
}
