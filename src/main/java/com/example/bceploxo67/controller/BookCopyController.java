package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.BookCopyModel;
import com.example.bceploxo67.service.BookCopyService;
import com.example.bceploxo67.repository.BookRepository;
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
@RequestMapping("/copies")
public class BookCopyController {

    @Autowired private BookCopyService bookCopyService;
    @Autowired private BookRepository bookRepository;

    @GetMapping
    public String listCopies(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) String id,
                             @RequestParam(required = false) String bookId,
                             @RequestParam(required = false) String status,
                             Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (bookId != null && !bookId.isEmpty()) filters.put("bookId", bookId);
        if (status != null && !status.isEmpty()) filters.put("status", status);

        List<BookCopyModel> copies = bookCopyService.findAll(page, size, filters);
        int total = bookCopyService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("copies", copies);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "bookCopies/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("copy", new BookCopyModel());
        return "bookCopies/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        BookCopyModel copy = bookCopyService.findById(id);
        if (copy == null) return "redirect:/copies";
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("copy", copy);
        return "bookCopies/form";
    }

    @PostMapping("/save")
    public String saveCopy(@Valid @ModelAttribute("copy") BookCopyModel copy,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("books", bookRepository.findAll());
            return "bookCopies/form";
        }
        if (copy.getId() == null) bookCopyService.add(copy);
        else bookCopyService.update(copy);
        return "redirect:/copies";
    }

    @PostMapping("/delete")
    public String deleteCopy(@RequestParam int id) {
        bookCopyService.delete(id);
        return "redirect:/copies";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("copies", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "bookCopies/list";
        }
        try {
            int copyId = Integer.parseInt(id);
            BookCopyModel copy = bookCopyService.findById(copyId);
            List<BookCopyModel> copies = copy != null ? List.of(copy) : List.of();
            model.addAttribute("copies", copies);
            if (copies.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("copies", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "bookCopies/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("copies", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "bookCopies/list";
        }
        List<BookCopyModel> copies;
        try {
            if ("bookId".equals(field)) {
                copies = bookCopyService.findByField("bookId", Integer.parseInt(value));
            } else if ("status".equals(field)) {
                copies = bookCopyService.findByField("status", value);
            } else {
                model.addAttribute("copies", List.of());
                model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                return "bookCopies/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("copies", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "bookCopies/list";
        }
        model.addAttribute("copies", copies);
        if (copies.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "bookCopies/list";
    }
}