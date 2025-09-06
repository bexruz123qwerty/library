package com.example.service;

import com.example.exception.BookNotFoundException;
import com.example.model.Book;

import java.util.ArrayList;
import java.util.List;

public class Library implements BaseService{

    private static List<Book> books = new ArrayList<>();

    @Override
    public String create(Book library) {
        books.add(library);
        return "Book " + library.getName() + " is created";
    }

    @Override
    public List<Book> getAll() {
        return books;
    }

    @Override
    public String getById(int id) {
        for (Book book: books){
            if(book.getId() == id){
                return book.toString();
            }
        }
        throw new BookNotFoundException("There is no book with id: " + id);
    }

    @Override
    public String deleteById(int id) {
        boolean removed = books.removeIf(book -> book.getId() == id);
        if (removed) {
            return "Book with id " + id + " was removed";
        }
        throw new BookNotFoundException("There is no book with id: " + id);
    }
}
