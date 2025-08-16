package com.divyesh.book_store.services.impl;

import com.divyesh.book_store.dto.BookDto;
import com.divyesh.book_store.entity.Book;
import com.divyesh.book_store.mapper.BookMapper;
import com.divyesh.book_store.repository.BooksStoreRepository;
import com.divyesh.book_store.services.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class BookServiceImplementation implements BookService {
    BooksStoreRepository booksStoreRepository;
    public BookServiceImplementation(BooksStoreRepository booksStoreRepository) {
        this.booksStoreRepository = booksStoreRepository;
    }


    @Override
    public BookDto createBook(BookDto bookDto) {
        Book book = BookMapper.mapToEntity(bookDto);
        Book savedBook = booksStoreRepository.save(book);
        return BookMapper.mapToDto(savedBook);
    }

    @Override
    public BookDto updateBook(BookDto bookDto) {
        Book existingBook;

        // Update fields
        existingBook = BookMapper.mapToEntity(bookDto);
        Book updatedBook = booksStoreRepository.save(existingBook);
        return BookMapper.mapToDto(updatedBook);
    }

    @Override
    public void deleteBook(String bookId) {
        booksStoreRepository.deleteBookById(bookId);

    }

    @Override
    public BookDto getBookById(String bookId) {
        Book book = booksStoreRepository.findBookById(bookId);
        if (book == null) {
            throw new RuntimeException("Book not found with id: " + bookId);
        }
        return BookMapper.mapToDto(book);
    }
     // AI SUGGESTED
    @Override
    public List<BookDto> getAllBooks() {
        return booksStoreRepository.findAll().stream()
                .map(BookMapper::mapToDto)
                .collect(Collectors.toList());
    }
}
