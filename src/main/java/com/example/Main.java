package com.example;

import com.example.exception.BookNotFoundException;
import com.example.model.Book;
import com.example.service.BaseService;
import com.example.service.Library;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BaseService service = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    1. Add book
                    2. Show all books
                    3. Find book by id
                    4. Delete book by id
                    5. Exit
                    """);
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter book id: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter book name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter author: ");
                        String author = scanner.nextLine();

                        Book book = new Book(id, name, author);
                        System.out.println(service.create(book));
                        break;

                    case 2:
                        List<Book> books = service.getAll();
                        if (books.isEmpty()) {
                            System.out.println("No books in library.");
                        } else {
                            books.forEach(System.out::println);
                        }
                        break;

                    case 3:
                        System.out.print("Enter id: ");
                        int searchId = scanner.nextInt();
                        System.out.println(service.getById(searchId));
                        break;

                    case 4:
                        System.out.print("Enter id: ");
                        int deleteId = scanner.nextInt();
                        System.out.println(service.deleteById(deleteId));
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (BookNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
