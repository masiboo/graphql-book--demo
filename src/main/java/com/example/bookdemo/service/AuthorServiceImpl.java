package com.example.bookdemo.service;

import com.example.bookdemo.dto.AuthorDto;
import com.example.bookdemo.dto.AuthorRequest;
import com.example.bookdemo.exception.ResourceNotFoundException;
import com.example.bookdemo.mapper.BookMapper;
import com.example.bookdemo.model.Author;
import com.example.bookdemo.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;

    @Override
    @Transactional(readOnly = true)
    public List<AuthorDto> getAllAuthors() {
        return bookMapper.toAuthorDtoList(authorRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public AuthorDto getAuthorById(Long id) {
        return bookMapper.toAuthorDto(getAuthorEntityById(id));
    }

    @Override
    public AuthorDto createAuthor(AuthorRequest request) {
        Author author = Author.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
        return bookMapper.toAuthorDto(authorRepository.save(author));
    }

    @Override
    public void deleteAuthor(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Author not found with id: " + id);
        }
        authorRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Author getAuthorEntityById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Author> getAllAuthorEntities() {
        return authorRepository.findAll();
    }
}
