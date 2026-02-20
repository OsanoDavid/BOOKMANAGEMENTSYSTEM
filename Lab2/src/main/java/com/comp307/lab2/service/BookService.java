package com.comp307.lab2.service;

import com.comp307.lab2.entity.Book;
import com.comp307.lab2.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) { this.bookRepository = bookRepository; }

    public List<Book> getAllBooks() { return bookRepository.findAll(); }
    public Book saveBook(Book book) { return bookRepository.save(book); }
    public Optional<Book> getById(Long id) { return bookRepository.findById(id); }
    public void delete(Long id) { bookRepository.deleteById(id); }
}