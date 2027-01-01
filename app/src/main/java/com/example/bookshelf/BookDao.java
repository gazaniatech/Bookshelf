package com.example.bookshelf;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BookDao {

    @Insert
    void insert(Book book);

    @Update
    void update(Book book);

    @Delete
    void delete(Book book);

    @Query("SELECT * FROM books ORDER BY title ASC")
    List<Book> getAllBooks();

    @Query("SELECT * FROM books WHERE title LIKE '%' || :searchQuery || '%'")
    List<Book> searchBooksByTitle(String searchQuery);

    @Query("SELECT COUNT(*) FROM books")
    int getBookCount();
}
