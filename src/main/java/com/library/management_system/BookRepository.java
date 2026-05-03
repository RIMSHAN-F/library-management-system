package com.library.management_system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT new com.library.management_system.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.publishedYear, b.price, b.genre, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthors();

    List<Book> findByGenre(String genre);

    List<Book> findByTitleContainingIgnoreCase(String title);
}