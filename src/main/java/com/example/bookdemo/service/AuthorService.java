package com.example.bookdemo.service;

import com.example.bookdemo.dto.AuthorDto;
import com.example.bookdemo.dto.AuthorRequest;
import com.example.bookdemo.model.Author;

import java.util.List;

public interface AuthorService {
    List<AuthorDto> getAllAuthors();
    AuthorDto getAuthorById(Long id);
    AuthorDto createAuthor(AuthorRequest request);
    void deleteAuthor(Long id);
    
    // For internal and GraphQL use
    Author getAuthorEntityById(Long id);
    List<Author> getAllAuthorEntities();
}
