package com.mycompany.librarysystem;

import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) throws Exception {
        Scanner kb = new Scanner(System.in);
        int libCapacity = 3;
        int bookCount = 0;
        ArrayList<Books> books = new ArrayList<>();
        Library myLibrary = new Library(books);

        System.out.println("Welcome to the Library System!");
        System.out.println("----------------------------------------------------------------------------------------------------");
        System.out.println();

        while (true) {
            System.out.println("""
                           Please choose an option: 
                           1-Add Book
                           2-Remove Book
                           3-Display Books
                           4-Exit""");
            System.out.println("Enter your option: ");
            int option = kb.nextInt();
            kb.nextLine();
            System.out.println();

            switch (option) {
                case 1 -> {
                    if (bookCount >= libCapacity) {
                        System.out.println("----------------------------------------------------------------------------------------------------");

                        System.out.println("The Library is full, cannot accept more books");

                    } else {

                        System.out.println("The library is not full, can accept more books");
                        System.out.println("----------------------------------------------------------------------------------------------------");

                        System.out.println(" Enter book title: ");
                        String title = kb.nextLine();
                        System.out.println("----------------------------------------------------------------------------------------------------");

                        System.out.println("Enter author's name");
                        String author = kb.nextLine();
                        System.out.println("----------------------------------------------------------------------------------------------------");

                        kb.nextLine();
                        myLibrary.addBook(new Books(title, author));
                        bookCount = books.size();
                    }
                }

                case 2 -> {
                    try {
                        System.out.println(" Enter the title of the book you want to remove ");
                        String remTitle = kb.nextLine();
                        myLibrary.removeBook(remTitle);
                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }
                }

                case 3 ->
                    myLibrary.listBooks();
                case 4 -> {
                    System.out.println(" Thank you for using our Library system ");

                    return;
                }

                default ->
                    System.out.println(" Invalid number , please select from 1 to 4 ");
            }

        }

    }
}
