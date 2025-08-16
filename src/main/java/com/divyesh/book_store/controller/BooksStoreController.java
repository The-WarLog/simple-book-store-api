package com.divyesh.book_store.controller;

import com.divyesh.book_store.dto.BookDto;
import com.divyesh.book_store.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/books")
public class BooksStoreController {

    private final BookService bookService;

    public BooksStoreController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET book by ID
    @GetMapping("/{bookId}")
    public ResponseEntity<Object> getBookById(@PathVariable String bookId) {
        try {
            BookDto bookDto = bookService.getBookById(bookId);
            return ResponseEntity.ok(bookDto);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching book: " + e.getMessage());
        }
    }

    // GET all books
    @GetMapping
    public ResponseEntity<Object> getAllBooks() {
        try {
            List<BookDto> books = bookService.getAllBooks();
            return ResponseEntity.ok(books);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching books: " + e.getMessage());
        }
    }

    // POST create new book
    @PostMapping
    public ResponseEntity<Object> createBook(@RequestBody BookDto bookDto) {
        try {
            BookDto createdBook = bookService.createBook(bookDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error creating book: " + e.getMessage());
        }
    }

    // PUT update book by ID
    @PutMapping("/{bookId}")
    public ResponseEntity<Object> updateBook(@PathVariable String bookId, @RequestBody BookDto bookDto) {
        try {
            // Ensure the ID in the path matches the ID in the request body
            if (!bookId.equals(bookDto.bookID())) {
                return ResponseEntity.badRequest()
                        .body("Book ID in path does not match ID in request body");
            }
            BookDto updatedBook = bookService.updateBook(bookDto);
            return ResponseEntity.ok(updatedBook);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating book: " + e.getMessage());
        }
    }

    // DELETE book by ID
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Object> deleteBook(@PathVariable String bookId) {
        try {
            bookService.deleteBook(bookId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting book: " + e.getMessage());
        }
    }
}