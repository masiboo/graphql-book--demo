package com.example.bookdemo.service;

import com.example.bookdemo.dto.BookDto;
import com.example.bookdemo.dto.BookRequest;
import com.example.bookdemo.model.Book;

import java.util.List;

public interface BookService {
    List<BookDto> getAllBooks();
    BookDto getBookById(Long id);
    BookDto createBook(BookRequest request);
    BookDto updateBook(Long id, BookRequest request);
    void deleteBook(Long id);
    
    // For GraphQL and internal use
    Book getBookEntityById(Long id);
    List<Book> getAllBookEntities();
}
