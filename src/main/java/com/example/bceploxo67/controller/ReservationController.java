package com.example.bceploxo67.controller;

import com.example.bceploxo67.model.ReservationModel;
import com.example.bceploxo67.service.ReservationService;
import com.example.bceploxo67.repository.BookRepository;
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
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired private ReservationService reservationService;
    @Autowired private UserRepository userRepository;
    @Autowired private BookRepository bookRepository;

    @GetMapping
    public String listReservations(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size,
                                   @RequestParam(required = false) String id,
                                   @RequestParam(required = false) String userId,
                                   @RequestParam(required = false) String bookId,
                                   @RequestParam(required = false) String status,
                                   Model model) {
        if (size > 10) size = 10;
        Map<String, String> filters = new HashMap<>();
        if (id != null && !id.isEmpty()) filters.put("id", id);
        if (userId != null && !userId.isEmpty()) filters.put("userId", userId);
        if (bookId != null && !bookId.isEmpty()) filters.put("bookId", bookId);
        if (status != null && !status.isEmpty()) filters.put("status", status);

        List<ReservationModel> reservations = reservationService.findAll(page, size, filters);
        int total = reservationService.count(filters);
        int totalPages = (int) Math.ceil((double) total / size);

        model.addAttribute("reservations", reservations);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("size", size);
        return "reservations/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("reservation", new ReservationModel());
        return "reservations/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        ReservationModel reservation = reservationService.findById(id);
        if (reservation == null) return "redirect:/reservations";
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("reservation", reservation);
        return "reservations/form";
    }

    @PostMapping("/save")
    public String saveReservation(@Valid @ModelAttribute("reservation") ReservationModel reservation,
                                  BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("users", userRepository.findAll());
            model.addAttribute("books", bookRepository.findAll());
            return "reservations/form";
        }
        if (reservation.getId() == null) reservationService.add(reservation);
        else reservationService.update(reservation);
        return "redirect:/reservations";
    }

    @PostMapping("/delete")
    public String deleteReservation(@RequestParam int id) {
        reservationService.delete(id);
        return "redirect:/reservations";
    }

    @GetMapping("/searchById")
    public String searchById(@RequestParam(required = false) String id, Model model) {
        if (id == null || id.trim().isEmpty()) {
            model.addAttribute("reservations", List.of());
            model.addAttribute("error", "Введите ID для поиска");
            return "reservations/list";
        }
        try {
            int resId = Integer.parseInt(id);
            ReservationModel res = reservationService.findById(resId);
            List<ReservationModel> list = res != null ? List.of(res) : List.of();
            model.addAttribute("reservations", list);
            if (list.isEmpty())
                model.addAttribute("error", "Запись с ID " + id + " не найдена");
        } catch (NumberFormatException e) {
            model.addAttribute("reservations", List.of());
            model.addAttribute("error", "ID должен быть числом");
        }
        return "reservations/list";
    }

    @GetMapping("/searchByField")
    public String searchByField(@RequestParam String field,
                                @RequestParam String value,
                                Model model) {
        if (value == null || value.trim().isEmpty()) {
            model.addAttribute("reservations", List.of());
            model.addAttribute("error", "Введите значение для поиска");
            return "reservations/list";
        }
        List<ReservationModel> list;
        try {
            switch (field) {
                case "userId":
                    list = reservationService.findByField("userId", Integer.parseInt(value));
                    break;
                case "bookId":
                    list = reservationService.findByField("bookId", Integer.parseInt(value));
                    break;
                case "status":
                    list = reservationService.findByField("status", value);
                    break;
                default:
                    model.addAttribute("reservations", List.of());
                    model.addAttribute("error", "Поиск по полю '" + field + "' не поддерживается");
                    return "reservations/list";
            }
        } catch (NumberFormatException e) {
            model.addAttribute("reservations", List.of());
            model.addAttribute("error", "Значение должно быть числом");
            return "reservations/list";
        }
        model.addAttribute("reservations", list);
        if (list.isEmpty()) model.addAttribute("error", "Ничего не найдено");
        return "reservations/list";
    }
}