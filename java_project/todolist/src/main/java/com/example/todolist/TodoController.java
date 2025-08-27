package com.example.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller // Tells Spring this class handles web requests
public class TodoController {

    @Autowired // Spring automatically provides an instance of TodoRepository
    private TodoRepository todoRepository;

    // This method handles GET requests to the main page ("/")
    @GetMapping("/")
    public String index(Model model) {
        // 1. Get all to-do items from the database
        model.addAttribute("todos", todoRepository.findAll());
        // 2. Create a new empty Todo object for the form
        model.addAttribute("newTodo", new Todo());
        // 3. Return the name of the HTML file to show (index.html)
        return "index";
    }

    // This method handles POST requests to "/add"
    @PostMapping("/add")
    public String addTodo(Todo newTodo) {
        // Save the new to-do item (from the form) to the database
        todoRepository.save(newTodo);
        // Redirect the user back to the main page
        return "redirect:/";
    }

     @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        // Find the to-do item by its ID and delete it
        todoRepository.deleteById(id);
        // Redirect the user back to the main page
        return "redirect:/";
    }
}

