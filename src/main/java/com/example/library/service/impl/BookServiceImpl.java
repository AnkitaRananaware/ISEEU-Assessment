package com.example.library.service.impl;



import com.example.library.dto.BookDTO;
import com.example.library.entity.Book;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book create(BookDTO req) {
        Book book = new Book();
        book.setBookName(req.getTitle());
        book.setBookAuthorName(req.getAuthor());
        book.setTotalCopies(req.getTotalCopies());
        book.setAvailableCopies(req.getTotalCopies());
        return bookRepository.save(book);
    }

    @Override
    public Book update(Long id, BookDTO req) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        /*int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();
        int newTotalCopies = req.getTotalCopies();
        int newAvailableCopies = newTotalCopies - borrowedCopies;*/
        int difference = req.getTotalCopies() - book.getTotalCopies();


        if (difference < 0) {
            difference = 0; // cannot have negative available copies
        }

        book.setBookName(req.getTitle());
        book.setBookAuthorName(req.getAuthor());
        book.setTotalCopies(req.getTotalCopies());
        book.setAvailableCopies(book.getAvailableCopies() + difference);
        return bookRepository.save(book);
    }

    @Override
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public List<Book> search(String title, String author) {
        if (title != null && !title.isBlank()) {
            return bookRepository.findByBookNameContainingIgnoreCase(title);
        }
        if (author != null && !author.isBlank()) {
            return bookRepository.findByBookAuthorNameContainingIgnoreCase(author);
        }
        return bookRepository.findAll();
    }

    @Override
    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }
}

