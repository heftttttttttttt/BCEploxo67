package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.AuthorModel;
import com.example.bceploxo67.model.BookModel;
import com.example.bceploxo67.model.GenreModel;
import com.example.bceploxo67.model.PublisherModel;
import com.example.bceploxo67.service.AuthorService;
import com.example.bceploxo67.service.BookService;
import com.example.bceploxo67.service.GenreService;
import com.example.bceploxo67.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class MainController {

    @Autowired private BookService bookService;
    @Autowired private AuthorService authorService;
    @Autowired private GenreService genreService;
    @Autowired private PublisherService publisherService;

    @GetMapping("/")
    public String home(Model model) {
        List<?> novinki = bookService.findAll(0, 3, Map.of());
        model.addAttribute("novinki", novinki);
        return "index";
    }

    @GetMapping("/catalog")
    public String catalog() {
        return "catalog";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String query, Model model) {
        if (query == null || query.trim().isEmpty()) {
            model.addAttribute("query", "");
            model.addAttribute("books", List.of());
            model.addAttribute("authors", List.of());
            model.addAttribute("genres", List.of());
            model.addAttribute("publishers", List.of());
            model.addAttribute("error", "Введите строку для поиска");
            return "searchResults";
        }

        String q = query.trim();

        List<BookModel> books = bookService.findByField("title", q);
        List<AuthorModel> authors = authorService.findByField("lastName", q);
        List<GenreModel> genres = genreService.findByField("name", q);
        List<PublisherModel> publishers = publisherService.findByField("name", q);

        int total = books.size() + authors.size() + genres.size() + publishers.size();

        model.addAttribute("query", q);
        model.addAttribute("books", books);
        model.addAttribute("authors", authors);
        model.addAttribute("genres", genres);
        model.addAttribute("publishers", publishers);

        if (total == 0) {
            model.addAttribute("error", "По запросу \"" + q + "\" ничего не найдено");
        }
        return "searchResults";
    }
}