package com.library.management_system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    List<Author> findByNationality(String nationality);
    List<Author> findByNameContainingIgnoreCase(String name);
}