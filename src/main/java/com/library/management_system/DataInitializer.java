package com.library.management_system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        Author a1  = authorRepository.save(new Author("Nadia Brennan",     "Irish",       1979, "nbrennan@bits.edu"));
        Author a2  = authorRepository.save(new Author("Riku Oshiro",       "Japanese",    1983, "roshiro@bits.edu"));
        Author a3  = authorRepository.save(new Author("Emeka Volta",       "Nigerian",    1971, "evolta@bits.edu"));
        Author a4  = authorRepository.save(new Author("Clara Mwangi",      "Kenyan",      1988, "cmwangi@bits.edu"));
        Author a5  = authorRepository.save(new Author("Tariq Pahlavi",     "Iranian",     1965, "tpahlavi@bits.edu"));
        Author a6  = authorRepository.save(new Author("Solène Archambault","French",      1992, "sarchambault@bits.edu"));
        Author a7  = authorRepository.save(new Author("Declan Forde",      "Scottish",    1958, "dforde@bits.edu"));
        Author a8  = authorRepository.save(new Author("Yuki Taneda",       "Japanese",    1977, "ytaneda@bits.edu"));
        Author a9  = authorRepository.save(new Author("Miriam Osei-Bonsu", "Ghanaian",    1969, "mosei@bits.edu"));
        Author a10 = authorRepository.save(new Author("Leo Casarini",      "Italian",     1985, "lcasarini@bits.edu"));

        bookRepository.save(new Book("A Map of Lost Islands",       "978-1-234-56789-0", 2011, new BigDecimal("14.99"), "Fantasy",    a1));
        bookRepository.save(new Book("Hollow Frequencies",          "978-1-234-56790-6", 2017, new BigDecimal("12.50"), "Thriller",   a2));
        bookRepository.save(new Book("The Salt Meridian",           "978-1-234-56791-3", 2019, new BigDecimal("18.00"), "Sci-fi",     a3));
        bookRepository.save(new Book("Driftwood Parliament",        "978-1-234-56792-0", 2008, new BigDecimal("11.99"), "Fiction",    a4));
        bookRepository.save(new Book("When Ravens Forget",          "978-1-234-56793-7", 2014, new BigDecimal("15.75"), "Mystery",    a5));
        bookRepository.save(new Book("The Cartographer's Daughter", "978-1-234-56794-4", 2016, new BigDecimal("13.25"), "Historical", a6));
        bookRepository.save(new Book("Iron Latitude",               "978-1-234-56795-1", 2005, new BigDecimal("9.99"),  "Thriller",   a7));
        bookRepository.save(new Book("Paper Tigers of Osaka",       "978-1-234-56796-8", 2020, new BigDecimal("17.50"), "Fiction",    a8));
        bookRepository.save(new Book("The Bone Cartographer",       "978-1-234-56797-5", 2012, new BigDecimal("16.00"), "Horror",     a9));
        bookRepository.save(new Book("Seventeen Moons Over Turin",  "978-1-234-56798-2", 2018, new BigDecimal("21.99"), "Romance",    a10));

        System.out.println("BITS Library: seeded 10 authors and 10 books.");
    }
}