package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.FineModel;
import com.example.bceploxo67.service.FineService;
import com.example.bceploxo67.repository.LoanRepository;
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
@RequestMapping("/fines")
public class FineController {

    @Autowired private FineService fineService;
    @Autowired private LoanRepository loanRepository;

    @GetMapping
    public String listFines(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String id,
                            @RequestParam(required = false) String loanId,
                            @RequestParam(required = false) String paid,
                            Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (loanId != null && !loanId.isEmpty()) filters.put("loanId", loanId);
        if (paid != null && !paid.isEmpty()) filters.put("paid", paid);

        List<FineModel> fines = fineService.findAll(page, size, filters);
        int total = fineService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("fines", fines);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "fines/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("loans", loanRepository.findAll());
        model.addAttribute("fine", new FineModel());
        return "fines/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        FineModel fine = fineService.findById(id);
        if (fine == null) return "redirect:/fines";
        model.addAttribute("loans", loanRepository.findAll());
        model.addAttribute("fine", fine);
        return "fines/form";
    }

    @PostMapping("/save")
    public String saveFine(@Valid @ModelAttribute("fine") FineModel fine,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("loans", loanRepository.findAll());
            return "fines/form";
        }
        if (fine.getId() == null) fineService.add(fine);
        else fineService.update(fine);
        return "redirect:/fines";
    }

    @PostMapping("/delete")
    public String deleteFine(@RequestParam int id) {
        fineService.delete(id);
        return "redirect:/fines";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("fines", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "fines/list";
        }
        try {
            int fineId = Integer.parseInt(id);
            FineModel fine = fineService.findById(fineId);
            List<FineModel> fines = fine != null ? List.of(fine) : List.of();
            model.addAttribute("fines", fines);
            if (fines.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("fines", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "fines/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("fines", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "fines/list";
        }
        List<FineModel> fines;
        try {
            switch (field) {
                case "loanId":
                    fines = fineService.findByField("loanId", Integer.parseInt(value));
                    break;
                case "paid":
                    fines = fineService.findByField("paid", Boolean.parseBoolean(value));
                    break;
                default:
                    model.addAttribute("fines", List.of());
                    model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                    return "fines/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("fines", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "fines/list";
        }
        model.addAttribute("fines", fines);
        if (fines.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "fines/list";
    }
}