package com.example.library.service;

import com.example.library.dto.BookDTO;
import com.example.library.entity.Book;

import java.util.List;

public interface BookService {

    Book create(BookDTO req);
    Book update(Long id, BookDTO req);
    void delete(Long id);
    List<Book> search(String title, String author);
    Book getById(Long id);
}
