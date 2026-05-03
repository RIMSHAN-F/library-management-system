package com.library.management_system.services;

import com.library.management_system.Author;
import com.library.management_system.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author createAuthor(Author author) {
        try {
            if (author.getName() == null || author.getName().isEmpty()) {
                throw new RuntimeException("Author name cannot be empty");
            }
            return authorRepository.save(author);
        } catch (Exception e) {
            throw new RuntimeException("Error creating author: " + e.getMessage());
        }
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    public Author updateAuthor(Long id, Author authorDetails) {
        try {
            Author author = authorRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
            author.setName(authorDetails.getName());
            author.setNationality(authorDetails.getNationality());
            author.setBirthYear(authorDetails.getBirthYear());
            author.setEmail(authorDetails.getEmail());
            return authorRepository.save(author);
        } catch (Exception e) {
            throw new RuntimeException("Error updating author: " + e.getMessage());
        }
    }
    public void deleteAuthor(Long id) {

    Author author = authorRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Author not found with id: " + id));

    authorRepository.delete(author);
    }
}