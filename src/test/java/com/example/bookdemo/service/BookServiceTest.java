package com.example.bookdemo.service;

import com.example.bookdemo.dto.BookDto;
import com.example.bookdemo.dto.BookRequest;
import com.example.bookdemo.exception.ResourceNotFoundException;
import com.example.bookdemo.mapper.BookMapper;
import com.example.bookdemo.model.Author;
import com.example.bookdemo.model.Book;
import com.example.bookdemo.repository.AuthorRepository;
import com.example.bookdemo.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book book;
    private BookDto bookDto;
    private BookRequest bookRequest;

    @BeforeEach
    void setUp() {
        author = Author.builder().id(1L).name("John Doe").email("john@example.com").build();
        book = Book.builder().id(1L).title("Test Book").isbn("12345").price(new BigDecimal("29.99")).author(author).build();
        bookDto = new BookDto();
        bookDto.setId(1L);
        bookDto.setTitle("Test Book");
        
        bookRequest = new BookRequest();
        bookRequest.setTitle("Test Book");
        bookRequest.setIsbn("12345");
        bookRequest.setPrice(new BigDecimal("29.99"));
        bookRequest.setAuthorId(1L);
    }

    @Test
    void getBookById_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookMapper.toDto(book)).thenReturn(bookDto);

        BookDto result = bookService.getBookById(1L);

        assertNotNull(result);
        assertEquals(bookDto.getTitle(), result.getTitle());
        verify(bookRepository).findById(1L);
    }

    @Test
    void getBookById_NotFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> bookService.getBookById(1L));
    }

    @Test
    void createBook_Success() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book);
        when(bookMapper.toDto(book)).thenReturn(bookDto);

        BookDto result = bookService.createBook(bookRequest);

        assertNotNull(result);
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void deleteBook_Success() {
        when(bookRepository.existsById(1L)).thenReturn(true);
        doNothing().when(bookRepository).deleteById(1L);

        bookService.deleteBook(1L);

        verify(bookRepository).deleteById(1L);
    }
}
