package com.example.bookdemo.graphql;

import com.example.bookdemo.dto.AuthorRequest;
import com.example.bookdemo.dto.BookRequest;
import com.example.bookdemo.model.Author;
import com.example.bookdemo.model.Book;
import com.example.bookdemo.service.AuthorService;
import com.example.bookdemo.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookGraphQLController {

    private final BookService bookService;
    private final AuthorService authorService;

    // --- Book Queries & Mutations ---

    @QueryMapping
    public List<Book> books() {
        return bookService.getAllBookEntities();
    }

    @QueryMapping
    public Book bookById(@Argument Long id) {
        return bookService.getBookEntityById(id);
    }

    @QueryMapping
    public List<Book> booksByPrice(@Argument Float maxPrice) {
        return bookService.getAllBookEntities().stream()
                .filter(book -> book.getPrice().floatValue() <= maxPrice)
                .toList();
    }


    @MutationMapping
    public Book createBook(@Argument String title, @Argument String isbn, @Argument Float price, @Argument Long authorId) {
        BookRequest request = new BookRequest();
        request.setTitle(title);
        request.setIsbn(isbn);
        request.setPrice(BigDecimal.valueOf(price));
        request.setAuthorId(authorId);
        
        var dto = bookService.createBook(request);
        return bookService.getBookEntityById(dto.getId());
    }

    @MutationMapping
    public Boolean deleteBook(@Argument Long id) {
        try {
            bookService.deleteBook(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // --- Author Queries & Mutations ---

    @QueryMapping
    public List<Author> authors() {
        return authorService.getAllAuthorEntities();
    }

    @QueryMapping
    public Author authorById(@Argument Long id) {
        return authorService.getAuthorEntityById(id);
    }

    @MutationMapping
    public Author createAuthor(@Argument String name, @Argument String email) {
        AuthorRequest request = new AuthorRequest();
        request.setName(name);
        request.setEmail(email);
        var dto = authorService.createAuthor(request);
        return authorService.getAuthorEntityById(dto.getId());
    }
}
