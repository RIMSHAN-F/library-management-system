package com.library.management_system;

import com.library.management_system.services.AuthorService;
import com.library.management_system.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;
    
    @Autowired
    private AuthorService authorService;
    
    // Home redirect
    @GetMapping("/")
    public String home() {
        return "redirect:/books/list";
    }
    
    // Show create form
    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        return "add-book";
    }
    
    // CREATE operation
    @PostMapping("/saveBook")
    public String saveBook(@ModelAttribute Book book,
                          @RequestParam("authorId") Long authorId,
                          RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(authorId)
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
            bookService.saveBook(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book saved successfully!");
            return "redirect:/books/list";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/add-book";
        }
    }
    
    // READ operation - List all books
    @GetMapping("/books/list")
    public String viewBooks(Model model) {
        List<Book> allBooks = bookService.getAllBooks();
        model.addAttribute("books", allBooks);
        return "book-list";
    }
    
    @GetMapping("/books/with-authors")
    public String listBooksWithAuthors(Model model) {
        List<BookAuthorDTO> booksWithAuthors = bookService.getAllBooksWithAuthors();
        model.addAttribute("booksWithAuthors", booksWithAuthors);
        return "book-author-join";
    }
    
    // Show update form
    @GetMapping("/books/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model,
                                 RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.getBookById(id)
                    .orElseThrow(() -> new RuntimeException("Book not found"));
            model.addAttribute("book", book);
            List<Author> authors = authorService.getAllAuthors();
            model.addAttribute("authors", authors);
            return "update-book";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/books/list";
        }
    }
    
    // UPDATE operation
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable Long id,
                            @ModelAttribute Book book,
                            @RequestParam("authorId") Long authorId,
                            RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(authorId)
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
            bookService.updateBook(id, book);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
            return "redirect:/books/list";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/books/edit/" + id;
        }
    }
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id,
                            RedirectAttributes redirectAttributes) {

        try {
            bookService.deleteBook(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Book deleted successfully."
            );

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Failed to delete book: " + e.getMessage()
            );
        }

        return "redirect:/books/list";
    }
}