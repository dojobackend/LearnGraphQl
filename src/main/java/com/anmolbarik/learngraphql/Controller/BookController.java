package com.anmolbarik.learngraphql.Controller;


import com.anmolbarik.learngraphql.model.Book;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Controller
public class BookController {


    private final List<Book> books = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public BookController() {
        // Pre-populate with some data
        books.add(new Book(counter.incrementAndGet(), "1984", "George Orwell"));
        books.add(new Book(counter.incrementAndGet(), "The Alchemist", "Paulo Coelho"));
    }

    @QueryMapping
    public List<Book> allBooks() {
        return books;
    }

    @QueryMapping
    public Book bookById(@Argument Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @MutationMapping
    public Book addBook(@Argument BookInput book) {
        Book newBook = new Book(counter.incrementAndGet(), book.title(), book.author());
        books.add(newBook);
        return newBook;
    }

    // GraphQL input record
    public record BookInput(String title, String author) {}

}