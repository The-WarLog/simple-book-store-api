package com.divyesh.book_store.repository;

import com.divyesh.book_store.entity.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

public interface BooksStoreRepository extends MongoRepository<Book, String> {
    @Query("{'bookID': ?0}")
    Book findBookById(String id);
    @Query("{'bookID': ?0}")
    @Update("{$set: {name: ?1}}")
    void updateBookNameById(String id, String name);
    @Query(value = "{'bookID': ?0}", delete = true)
    void deleteBookById(String id);
}