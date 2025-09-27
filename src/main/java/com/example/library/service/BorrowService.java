package com.example.library.service;

import com.example.library.entity.BorrowRecord;

import java.util.List;

public interface BorrowService {
    void borrowBook(String username, Long bookId);
    void returnBook(String username, Long bookId);
    List<BorrowRecord> history(String username);
}
