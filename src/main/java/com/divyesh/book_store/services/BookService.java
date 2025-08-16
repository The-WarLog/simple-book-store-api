package com.divyesh.book_store.services;

import com.divyesh.book_store.dto.BookDto;

import java.util.List;

public interface BookService {
    public BookDto createBook(BookDto bookDto);
    public BookDto updateBook(BookDto bookDto);
    public void deleteBook(String bookId);
    public BookDto getBookById(String bookId);
    public List<BookDto> getAllBooks();
}
