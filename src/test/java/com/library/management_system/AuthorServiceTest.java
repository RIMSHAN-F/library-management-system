package com.library.management_system;

import com.library.management_system.services.AuthorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @Test
    public void testGetAllAuthors() {
        Author a1 = new Author("Author One", "British", 1960, "a1@test.com");
        Author a2 = new Author("Author Two", "American", 1975, "a2@test.com");

        when(authorRepository.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<Author> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    public void testCreateAuthor() {
        Author author = new Author("New Author", "French", 1980, "new@test.com");

        when(authorRepository.save(author)).thenReturn(author);

        Author result = authorService.createAuthor(author);

        assertNotNull(result);
        assertEquals("New Author", result.getName());
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    public void testCreateAuthor_EmptyName_ThrowsException() {
        Author author = new Author();
        author.setName("");

        assertThrows(RuntimeException.class, () -> authorService.createAuthor(author));
        verify(authorRepository, never()).save(any());
    }

    @Test
    public void testGetAuthorById() {
        Author author = new Author("Find Me", "German", 1955, "find@test.com");
        author.setId(5L);

        when(authorRepository.findById(5L)).thenReturn(Optional.of(author));

        Optional<Author> result = authorService.getAuthorById(5L);

        assertTrue(result.isPresent());
        assertEquals("Find Me", result.get().getName());
    }

    @Test
    public void testUpdateAuthor() {
        Author existing = new Author("Old Name", "British", 1960, "old@test.com");
        existing.setId(1L);
        Author updates = new Author("New Name", "American", 1965, "new@test.com");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(authorRepository.save(any(Author.class))).thenReturn(existing);

        Author result = authorService.updateAuthor(1L, updates);

        assertEquals("New Name", result.getName());
        assertEquals("American", result.getNationality());
        verify(authorRepository, times(1)).save(existing);
    }

    @Test
    public void testUpdateAuthor_NotFound_ThrowsException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () ->
                authorService.updateAuthor(99L, new Author()));
    }
}