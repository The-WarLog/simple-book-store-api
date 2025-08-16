package com.divyesh.book_store.entity;

public record Book(
        String name,
        String author,
        String bookID,
        String price,
        String description
) {
}
