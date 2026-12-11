package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.LoanModel;
import com.example.bceploxo67.service.LoanService;
import com.example.bceploxo67.repository.BookCopyRepository;
import com.example.bceploxo67.repository.UserRepository;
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
@RequestMapping("/loans")
public class LoanController {

    @Autowired private LoanService loanService;
    @Autowired private UserRepository userRepository;
    @Autowired private BookCopyRepository bookCopyRepository;

    @GetMapping
    public String listLoans(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String id,
                            @RequestParam(required = false) String userId,
                            @RequestParam(required = false) String status,
                            Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (userId != null && !userId.isEmpty()) filters.put("userId", userId);
        if (status != null && !status.isEmpty()) filters.put("status", status);

        List<LoanModel> loans = loanService.findAll(page, size, filters);
        int total = loanService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("loans", loans);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "loans/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("copies", bookCopyRepository.findAll());
        model.addAttribute("loan", new LoanModel());
        return "loans/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        LoanModel loan = loanService.findById(id);
        if (loan == null) return "redirect:/loans";
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("copies", bookCopyRepository.findAll());
        model.addAttribute("loan", loan);
        return "loans/form";
    }

    @PostMapping("/save")
    public String saveLoan(@Valid @ModelAttribute("loan") LoanModel loan,
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("users", userRepository.findAll());
            model.addAttribute("copies", bookCopyRepository.findAll());
            return "loans/form";
        }
        if (loan.getId() == null) loanService.add(loan);
        else loanService.update(loan);
        return "redirect:/loans";
    }

    @PostMapping("/delete")
    public String deleteLoan(@RequestParam int id) {
        loanService.delete(id);
        return "redirect:/loans";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("loans", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "loans/list";
        }
        try {
            int loanId = Integer.parseInt(id);
            LoanModel loan = loanService.findById(loanId);
            List<LoanModel> loans = loan != null ? List.of(loan) : List.of();
            model.addAttribute("loans", loans);
            if (loans.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("loans", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "loans/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("loans", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "loans/list";
        }
        List<LoanModel> loans;
        try {
            switch (field) {
                case "userId":
                    loans = loanService.findByField("userId", Integer.parseInt(value));
                    break;
                case "copyId":
                    loans = loanService.findByField("copyId", Integer.parseInt(value));
                    break;
                case "status":
                    loans = loanService.findByField("status", value);
                    break;
                default:
                    model.addAttribute("loans", List.of());
                    model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                    return "loans/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("loans", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "loans/list";
        }
        model.addAttribute("loans", loans);
        if (loans.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "loans/list";
    }
}