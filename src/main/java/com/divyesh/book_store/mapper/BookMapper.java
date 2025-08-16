package com.divyesh.book_store.mapper;

import com.divyesh.book_store.dto.BookDto;
import com.divyesh.book_store.entity.Book;

public class BookMapper {
    public  static BookDto mapToDto(Book book) {
        BookDto bookDto = new BookDto(
                book.name(),
                book.author(),
                book.bookID(),
                book.price(),
                book.description()
        );
        return bookDto;
    }
    public  static Book mapToEntity(BookDto bookDto) {
        Book book = new Book(
                bookDto.name(),
                bookDto.author(),
                bookDto.bookID(),
                bookDto.price(),
                bookDto.description()
        );
        return book;
    }

}
