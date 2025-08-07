package com.mycompany.librarysystem;

import java.util.ArrayList;

public class Library {

    private ArrayList<Books> books;

    public Library(ArrayList<Books> books) {
        this.books = books;
    }

    public void addBook(Books book) {
        books.add(book);
        System.out.println(book.getTitle() + " Book has been added ");

    }

    public void removeBook(String title) throws Exception{
        boolean isFound = false;
    
        for (Books book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                books.remove(book);
                System.out.println(title + " has been removed");
                isFound = true;
               
            }
        }
        if(!isFound){
            throw new Exception(" The book " + title + " is not found");
        
        }

    }

    public void listBooks() {
        System.out.println("\nBooks in the Library");
        if (books.isEmpty()) {
            System.out.println(" No books in the Library");

        } else {
            for (Books names : books) {
                System.out.println(">" + names.getTitle() + " by " + names.getAuthor());

            }

        }

    }

}
