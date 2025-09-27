package com.example.library.controller;

import com.example.library.dto.UserBorrowDTO;
import com.example.library.entity.BorrowRecord;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BorrowController {

    private final BorrowService borrowService;
    public BorrowController(BorrowService borrowService) { this.borrowService = borrowService; }

    /**
     * Borrow a book for the authenticated user.
     *
     * @param user Authenticated user's details injected by Spring Security.
     * @param req  UserBorrowDTO containing the ID of the book to borrow.
     * @return HTTP 200 OK with success message if the book is borrowed successfully.
     * @throws ResourceNotFoundException if the book does not exist.
     * @throws IllegalStateException if the book is not available for borrowing.
     */
    @PostMapping("/borrow")
    public ResponseEntity<?> borrowBook(@AuthenticationPrincipal UserDetails user,
                                        @Valid @RequestBody UserBorrowDTO req) {
        borrowService.borrowBook(user.getUsername(), req.getBookId());
        return ResponseEntity.ok("Book borrowed successfully");
    }


    /**
     * Return a borrowed book for the authenticated user.
     *
     * @param user Authenticated user's details injected by Spring Security.
     * @param req  UserBorrowDTO containing the ID of the book to return.
     * @return HTTP 200 OK with success message if the book is returned successfully.
     * @throws ResourceNotFoundException if the borrow record does not exist.
     */
    @PostMapping("/return")
    public ResponseEntity<?> returnBook(@AuthenticationPrincipal UserDetails user,
                                        @Valid @RequestBody UserBorrowDTO req) {
        borrowService.returnBook(user.getUsername(), req.getBookId());
        return ResponseEntity.ok("Book returned successfully");
    }

    /**
     * Get the borrowing history of the authenticated user.
     *
     * @param user Authenticated user's details injected by Spring Security.
     * @return List of BorrowRecord for the user with HTTP 200 OK.
     */
    @GetMapping("/history")
    public ResponseEntity<List<BorrowRecord>> history(@AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(borrowService.history(user.getUsername()));
    }
}

