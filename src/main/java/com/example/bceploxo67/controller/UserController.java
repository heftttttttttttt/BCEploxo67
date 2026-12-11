package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.UserModel;
import com.example.bceploxo67.service.UserService;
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
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String id,
                            @RequestParam(required = false) String username,
                            @RequestParam(required = false) String lastName,
                            @RequestParam(required = false) String status,
                            Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (username != null && !username.isEmpty()) filters.put("username", username);
        if (lastName != null && !lastName.isEmpty()) filters.put("lastName", lastName);
        if (status != null && !status.isEmpty()) filters.put("status", status);

        List<UserModel> users = userService.findAll(page, size, filters);
        int total = userService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("users", users);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "users/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new UserModel());
        return "users/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        UserModel user = userService.findById(id);
        if (user == null) return "redirect:/users";
        model.addAttribute("user", user);
        return "users/form";
    }

    @PostMapping("/save")
    public String saveUser(@Valid @ModelAttribute("user") UserModel user,
                           BindingResult result) {
        if (result.hasErrors()) return "users/form";
        if (user.getId() == null) userService.add(user);
        else userService.update(user);
        return "redirect:/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam int id) {
        userService.delete(id);
        return "redirect:/users";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("users", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "users/list";
        }
        try {
            int userId = Integer.parseInt(id);
            UserModel user = userService.findById(userId);
            List<UserModel> users = user != null ? List.of(user) : List.of();
            model.addAttribute("users", users);
            if (users.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("users", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "users/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("users", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "users/list";
        }
        List<UserModel> users;
        try {
            switch (field) {
                case "lastName":
                    users = userService.findByField("lastName", value);
                    break;
                case "status":
                    users = userService.findByField("status", value);
                    break;
                case "idRole":
                    users = userService.findByField("idRole", Integer.parseInt(value));
                    break;
                default:
                    model.addAttribute("users", List.of());
                    model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                    return "users/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("users", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "users/list";
        }
        model.addAttribute("users", users);
        if (users.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "users/list";
    }
}