package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.AuthorModel;
import com.example.bceploxo67.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public String listAuthors(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(required = false) String id,
                              @RequestParam(required = false) String lastName,
                              @RequestParam(required = false) String firstName,
                              Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (lastName != null && !lastName.isEmpty()) filters.put("lastName", lastName);
        if (firstName != null && !firstName.isEmpty()) filters.put("firstName", firstName);

        List<AuthorModel> authors = authorService.findAll(page, size, filters);
        int total = authorService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("authors", authors);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "authors/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new AuthorModel());
        return "authors/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        AuthorModel author = authorService.findById(id);
        if (author == null) return "redirect:/authors";
        model.addAttribute("author", author);
        return "authors/form";
    }

    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Integer id, Model model) {
        AuthorModel author = authorService.findById(id);
        if (author == null) return "redirect:/authors";
        model.addAttribute("author", author);
        return "authors/view";
    }

    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") AuthorModel author,
                             BindingResult result) {
        if (result.hasErrors()) return "authors/form";
        if (author.getId() == null) authorService.add(author);
        else authorService.update(author);
        return "redirect:/authors";
    }

    @PostMapping("/delete")
    public String deleteAuthor(@RequestParam int id) {
        authorService.delete(id);
        return "redirect:/authors";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("authors", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "authors/list";
        }
        try {
            int authorId = Integer.parseInt(id);
            AuthorModel author = authorService.findById(authorId);
            List<AuthorModel> authors = author != null ? List.of(author) : List.of();
            model.addAttribute("authors", authors);
            if (authors.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("authors", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "authors/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("authors", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "authors/list";
        }
        List<AuthorModel> authors;
        switch (field) {
            case "lastName":
            case "firstName":
                authors = authorService.findByField(field, value);
                break;
            default:
                model.addAttribute("authors", List.of());
                model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                return "authors/list";
        }
        model.addAttribute("authors", authors);
        if (authors.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "authors/list";
    }
}