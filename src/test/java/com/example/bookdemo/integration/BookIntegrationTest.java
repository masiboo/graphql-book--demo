package com.example.bookdemo.integration;

import com.example.bookdemo.dto.BookRequest;
import com.example.bookdemo.model.Author;
import com.example.bookdemo.repository.AuthorRepository;
import com.example.bookdemo.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
class BookIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Long authorId;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        Author author = Author.builder()
                .name("Jane Smith")
                .email("jane@example.com")
                .build();
        author = authorRepository.save(author);
        authorId = author.getId();
    }

    @Test
    void testCreateAndGetBook() {
        BookRequest request = new BookRequest();
        request.setTitle("Integration Test Book");
        request.setIsbn("987654321");
        request.setPrice(new BigDecimal("19.99"));
        request.setAuthorId(authorId);

        ResponseEntity<Object> response = restTemplate.postForEntity("/api/books", request, Object.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());

        ResponseEntity<Object[]> getResponse = restTemplate.getForEntity("/api/books", Object[].class);
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertNotNull(getResponse.getBody());
        assertEquals(1, getResponse.getBody().length);
    }
}
