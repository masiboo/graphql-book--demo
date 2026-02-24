package com.example.bookdemo.mapper;

import com.example.bookdemo.dto.AuthorDto;
import com.example.bookdemo.dto.BookDto;
import com.example.bookdemo.model.Author;
import com.example.bookdemo.model.Book;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookDto toDto(Book book);

    List<BookDto> toDtoList(List<Book> books);

    AuthorDto toAuthorDto(Author author);
    
    List<AuthorDto> toAuthorDtoList(List<Author> authors);
}
