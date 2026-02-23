package com.telangana.kitchen.controller;

import com.telangana.kitchen.model.MenuItem;
import com.telangana.kitchen.repository.MenuRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@CrossOrigin(origins = "*") // Important: This allows your HTML to talk to Java
public class MenuController {

    private final MenuRepository repository;

    // This connects the repository automatically
    public MenuController(MenuRepository repository) {
        this.repository = repository;
    }

    // This handles the 'fetch' request from your JavaScript
    @GetMapping
    public List<MenuItem> getAllItems() {
        return repository.findAll();
    }
}