package com.library.management_system;
import com.library.management_system.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/authors")
public class AuthorController {
    
    @Autowired
    private AuthorService authorService;
    
    // Show create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        return "add-author";
    }
    
    // CREATE operation
    @PostMapping("/save")
    public String createAuthor(@ModelAttribute("author") Author author, 
                              RedirectAttributes redirectAttributes) {
        try {
            authorService.createAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author created successfully!");
            return "redirect:/authors/list";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/authors/new";
        }
    }
    
    // READ operation - List all
    @GetMapping("/list")
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        return "author-list";
    }
    
    // Show update form
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model, 
                                 RedirectAttributes redirectAttributes) {
        try {
            Author author = authorService.getAuthorById(id)
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            model.addAttribute("author", author);
            return "update-author";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/authors/list";
        }
    }
    
    // UPDATE operation
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id, 
                              @ModelAttribute("author") Author author,
                              RedirectAttributes redirectAttributes) {
        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
            return "redirect:/authors/list";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error: " + e.getMessage());
            return "redirect:/authors/edit/" + id;
        }
    }
    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id,
                           RedirectAttributes redirectAttributes) {

        try {
            authorService.deleteAuthor(id);
            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Author deleted successfully."
            );

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Failed to delete author: " + e.getMessage()
            );
        }

        return "redirect:/authors/list";
}
}