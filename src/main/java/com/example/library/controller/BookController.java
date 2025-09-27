package com.example.library.controller;
import com.example.library.dto.BookDTO;
import com.example.library.entity.Book;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }

    /**
     * Search for books by title and/or author.
     *
     * @param title  Optional query parameter to search by book title.
     * @param author Optional query parameter to search by author name.
     * @return List of books matching the search criteria with HTTP 200 OK.
     */
    @GetMapping
    public ResponseEntity<List<Book>> search(@RequestParam(required = false) String title,
                                             @RequestParam(required = false) String author) {
        return ResponseEntity.ok(bookService.search(title, author));
    }


    /**
     * Get book details by its ID.
     *
     * @param id ID of the book to retrieve.
     * @return Book object with the given ID with HTTP 200 OK.
     * @throws ResourceNotFoundException if the book does not exist.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getById(id));
    }

    /**
     * Create a new book entry.
     * Accessible only by users with ADMIN role.
     *
     * @param req BookDTO object containing book information (title, author, copies).
     * @return Created Book object with HTTP 201 CREATED.
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> create(@Valid @RequestBody BookDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(req));
    }

    /**
     * Update an existing book.
     * Accessible only by users with ADMIN role.
     *
     * @param id  ID of the book to update.
     * @param req BookDTO object containing updated book information.
     * @return Updated Book object with HTTP 200 OK.
     * @throws ResourceNotFoundException if the book does not exist.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Book> update(@PathVariable Long id, @Valid @RequestBody BookDTO req) {
        return ResponseEntity.ok(bookService.update(id, req));
    }

    /**
     * Delete a book by its ID.
     * Accessible only by users with ADMIN role.
     *
     * @param id ID of the book to delete.
     * @return HTTP 204 NO CONTENT if deletion is successful.
     * @throws ResourceNotFoundException if the book does not exist.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

