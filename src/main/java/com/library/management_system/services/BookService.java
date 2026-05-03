package com.library.management_system.services;

import com.library.management_system.Book;
import com.library.management_system.BookAuthorDTO;
import com.library.management_system.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    // CREATE
    public Book saveBook(Book book) {
        try {
            if (book.getTitle() == null || book.getTitle().isEmpty()) {
                throw new RuntimeException("Book title cannot be empty");
            }
            return bookRepository.save(book);
        } catch (Exception e) {
            throw new RuntimeException("Error creating book: " + e.getMessage());
        }
    }
    
    // READ
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    public List<BookAuthorDTO> getAllBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }
    
    // UPDATE
    public Book updateBook(Long id, Book bookDetails) {
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
            
            book.setTitle(bookDetails.getTitle());
            book.setIsbn(bookDetails.getIsbn());
            book.setPublishedYear(bookDetails.getPublishedYear());
            book.setPrice(bookDetails.getPrice());
            book.setGenre(bookDetails.getGenre());
            book.setAuthor(bookDetails.getAuthor());
            
            return bookRepository.save(book);
        } catch (Exception e) {
            throw new RuntimeException("Error updating book: " + e.getMessage());
        }
    }
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with id: " + id));

        bookRepository.delete(book);
    }
}