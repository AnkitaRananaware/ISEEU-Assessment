package com.example.library.service.impl;



import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.entity.UserEntity;
import com.example.library.exception.BookNotAvailableException;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.BorrowService;
import com.example.library.util.BorrowStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class BorrowServiceImpl implements BorrowService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public BorrowServiceImpl(UserRepository userRepository,
                             BookRepository bookRepository,
                             BorrowRecordRepository borrowRecordRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Override
    @Transactional
    public void borrowBook(String username, Long bookId) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new BookNotAvailableException("No available copies for this book");
        }

        // Prevent borrowing same book twice without returning
        borrowRecordRepository.findByUserIdAndBookIdAndStatus(user.getId(), book.getId(), BorrowStatus.BORROWED)
                .ifPresent(r -> { throw new BookNotAvailableException("Book already borrowed by this user"); });

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setBorrowDate(LocalDateTime.now());
        record.setStatus(BorrowStatus.BORROWED);
        borrowRecordRepository.save(record);
    }

    @Override
    @Transactional
    public void returnBook(String username, Long bookId) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        BorrowRecord record = borrowRecordRepository
                .findByUserIdAndBookIdAndStatus(user.getId(), bookId, BorrowStatus.BORROWED)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found"));

        record.setReturnDate(LocalDateTime.now());
        record.setStatus(BorrowStatus.RETURNED);
        borrowRecordRepository.save(record);

        Book book = record.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
    }

    @Override
    public List<BorrowRecord> history(String username) {
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return borrowRecordRepository.findByUserIdOrderByBorrowDateDesc(user.getId());
    }
}

