package com.comp307.lab2.controller;

import com.comp307.lab2.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final BookService bookService;

    // Constructor injection: tells Spring to bring in the BookService
    public HomeController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String viewHomePage(Model model) {
        // 1. Get all books from the database
        // 2. Add them to the 'model' so the HTML can see them
        model.addAttribute("listBooks", bookService.getAllBooks()); 
        
        // 3. Return the name of the HTML file (src/main/resources/templates/book/list.html)
        return "book/list"; 
    }
}