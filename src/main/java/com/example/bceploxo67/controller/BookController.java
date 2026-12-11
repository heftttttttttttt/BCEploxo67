package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.BookModel;
import com.example.bceploxo67.service.BookService;
import com.example.bceploxo67.repository.AuthorRepository;
import com.example.bceploxo67.repository.GenreRepository;
import com.example.bceploxo67.repository.PublisherRepository;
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
@RequestMapping("/books")
public class BookController {

    @Autowired private BookService bookService;
    @Autowired private AuthorRepository authorRepository;
    @Autowired private GenreRepository genreRepository;
    @Autowired private PublisherRepository publisherRepository;

    @GetMapping
    public String listBooks(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String id,
                            @RequestParam(required = false) String title,
                            @RequestParam(required = false) String authorId,
                            Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (title != null && !title.isEmpty()) filters.put("title", title);
        if (authorId != null && !authorId.isEmpty()) filters.put("authorId", authorId);

        List<BookModel> books = bookService.findAll(page, size, filters);
        int total = bookService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("books", books);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "books/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("authors", authorRepository.findAll());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("publishers", publisherRepository.findAll());
        model.addAttribute("book", new BookModel());
        return "books/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        BookModel book = bookService.findById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("authors", authorRepository.findAll());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("publishers", publisherRepository.findAll());
        model.addAttribute("book", book);
        return "books/form";
    }

    @GetMapping("/{id}")
    public String viewBook(@PathVariable Integer id, Model model) {
        BookModel book = bookService.findById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "books/view";
    }

    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") BookModel book,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorRepository.findAll());
            model.addAttribute("genres", genreRepository.findAll());
            model.addAttribute("publishers", publisherRepository.findAll());
            return "books/form";
        }
        if (book.getId() == null) bookService.add(book);
        else bookService.update(book);
        return "redirect:/books";
    }

    @PostMapping("/delete")
    public String deleteBook(@RequestParam int id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("books", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "books/list";
        }
        try {
            int bookId = Integer.parseInt(id);
            BookModel book = bookService.findById(bookId);
            List<BookModel> books = book != null ? List.of(book) : List.of();
            model.addAttribute("books", books);
            if (books.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("books", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "books/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("books", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "books/list";
        }
        List<BookModel> books;
        try {
            switch (field) {
                case "title":
                    books = bookService.findByField("title", value);
                    break;
                case "authorId":
                    books = bookService.findByField("authorId", Integer.parseInt(value));
                    break;
                case "genreId":
                    books = bookService.findByField("genreId", Integer.parseInt(value));
                    break;
                case "publisherId":
                    books = bookService.findByField("publisherId", Integer.parseInt(value));
                    break;
                default:
                    model.addAttribute("books", List.of());
                    model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                    return "books/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("books", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "books/list";
        }
        model.addAttribute("books", books);
        if (books.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "books/list";
    }
}