package com.example.bookdemo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BookDto {
    private Long id;
    private String title;
    private String isbn;
    private BigDecimal price;
    private AuthorDto author;
}
