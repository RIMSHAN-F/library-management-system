package com.library.management_system;

import com.library.management_system.services.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookRepositoryTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    public void testGetAllBooks() {
        Author author = new Author("Test Author", "British", 1970, "test@example.com");
        author.setId(1L);
        Book book1 = new Book("Book One", "123", 2000, new BigDecimal("10.00"), "Fiction", author);
        Book book2 = new Book("Book Two", "456", 2001, new BigDecimal("12.00"), "Drama", author);

        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    public void testSaveBook() {
        Author author = new Author("Test Author", "British", 1970, "test@example.com");
        author.setId(1L);
        Book book = new Book("New Book", "789", 2022, new BigDecimal("15.00"), "Fiction", author);

        when(bookRepository.save(book)).thenReturn(book);

        Book saved = bookService.saveBook(book);

        assertNotNull(saved);
        assertEquals("New Book", saved.getTitle());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    public void testSaveBook_EmptyTitle_ThrowsException() {
        Book book = new Book();
        book.setTitle("");

        assertThrows(RuntimeException.class, () -> bookService.saveBook(book));
        verify(bookRepository, never()).save(any());
    }

    @Test
    public void testGetBookById() {
        Author author = new Author("Test Author", "British", 1970, "test@example.com");
        author.setId(1L);
        Book book = new Book("Test Book", "111", 2020, new BigDecimal("9.99"), "Mystery", author);
        book.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookService.getBookById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Book", result.get().getTitle());
    }

    @Test
    public void testUpdateBook() {
        Author author = new Author("Test Author", "British", 1970, "test@example.com");
        author.setId(1L);
        Book existing = new Book("Old Title", "111", 2020, new BigDecimal("9.99"), "Fiction", author);
        existing.setId(1L);
        Book updated = new Book("New Title", "222", 2021, new BigDecimal("14.99"), "Drama", author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(bookRepository.save(any(Book.class))).thenReturn(existing);

        Book result = bookService.updateBook(1L, updated);

        assertEquals("New Title", result.getTitle());
        verify(bookRepository, times(1)).save(existing);
    }
}