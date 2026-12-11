package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.PublisherModel;
import com.example.bceploxo67.service.PublisherService;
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
@RequestMapping("/publishers")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @GetMapping
    public String listPublishers(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size,
                                 @RequestParam(required = false) String id,
                                 @RequestParam(required = false) String name,
                                 Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (name != null && !name.isEmpty()) filters.put("name", name);

        List<PublisherModel> publishers = publisherService.findAll(page, size, filters);
        int total = publisherService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("publishers", publishers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "publishers/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("publisher", new PublisherModel());
        return "publishers/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        PublisherModel publisher = publisherService.findById(id);
        if (publisher == null) return "redirect:/publishers";
        model.addAttribute("publisher", publisher);
        return "publishers/form";
    }

    @PostMapping("/save")
    public String savePublisher(@Valid @ModelAttribute("publisher") PublisherModel publisher,
                                BindingResult result) {
        if (result.hasErrors()) return "publishers/form";
        if (publisher.getId() == null) publisherService.add(publisher);
        else publisherService.update(publisher);
        return "redirect:/publishers";
    }

    @PostMapping("/delete")
    public String deletePublisher(@RequestParam int id) {
        publisherService.delete(id);
        return "redirect:/publishers";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("publishers", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "publishers/list";
        }
        try {
            int publisherId = Integer.parseInt(id);
            PublisherModel publisher = publisherService.findById(publisherId);
            List<PublisherModel> publishers = publisher != null ? List.of(publisher) : List.of();
            model.addAttribute("publishers", publishers);
            if (publishers.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("publishers", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "publishers/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("publishers", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "publishers/list";
        }
        List<PublisherModel> publishers;
        if ("name".equals(field)) {
            publishers = publisherService.findByField("name", value);
        } else {
            model.addAttribute("publishers", List.of());
            model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
            return "publishers/list";
        }
        model.addAttribute("publishers", publishers);
        if (publishers.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "publishers/list";
    }
}