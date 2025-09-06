package com.example.service;

import com.example.model.Book;

import java.util.List;

public interface BaseService {

    String create(Book library);
    List<Book> getAll();
    String getById(int id);
    String deleteById(int id);
}
