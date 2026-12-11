package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.GenreModel;
import com.example.bceploxo67.service.GenreService;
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
@RequestMapping("/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping
    public String listGenres(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) String id,
                             @RequestParam(required = false) String name,
                             Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (name != null && !name.isEmpty()) filters.put("name", name);

        List<GenreModel> genres = genreService.findAll(page, size, filters);
        int total = genreService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("genres", genres);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "genres/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("genre", new GenreModel());
        return "genres/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        GenreModel genre = genreService.findById(id);
        if (genre == null) return "redirect:/genres";
        model.addAttribute("genre", genre);
        return "genres/form";
    }

    @GetMapping("/{id}")
    public String viewGenre(@PathVariable Integer id, Model model) {
        GenreModel genre = genreService.findById(id);
        if (genre == null) return "redirect:/genres";
        model.addAttribute("genre", genre);
        return "genres/view";
    }

    @PostMapping("/save")
    public String saveGenre(@Valid @ModelAttribute("genre") GenreModel genre,
                            BindingResult result) {
        if (result.hasErrors()) return "genres/form";
        if (genre.getId() == null) genreService.add(genre);
        else genreService.update(genre);
        return "redirect:/genres";
    }

    @PostMapping("/delete")
    public String deleteGenre(@RequestParam int id) {
        genreService.delete(id);
        return "redirect:/genres";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("genres", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "genres/list";
        }
        try {
            int genreId = Integer.parseInt(id);
            GenreModel genre = genreService.findById(genreId);
            List<GenreModel> genres = genre != null ? List.of(genre) : List.of();
            model.addAttribute("genres", genres);
            if (genres.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("genres", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "genres/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("genres", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "genres/list";
        }
        List<GenreModel> genres;
        if ("name".equals(field)) {
            genres = genreService.findByField("name", value);
        } else {
            model.addAttribute("genres", List.of());
            model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
            return "genres/list";
        }
        model.addAttribute("genres", genres);
        if (genres.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "genres/list";
    }
}