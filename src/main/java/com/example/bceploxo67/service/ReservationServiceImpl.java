package com.example.bceploxo67.service;

import com.example.bceploxo67.model.ReservationModel;
import com.example.bceploxo67.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Override
    public List<ReservationModel> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public List<ReservationModel> findAll(int page, int size, Map<String, String> filters) {
        return reservationRepository.findAll().stream()
                .filter(r -> filters.get("id") == null ||
                        r.getId().toString().equals(filters.get("id")))
                .filter(r -> filters.get("userId") == null ||
                        r.getUser().getId().toString().equals(filters.get("userId")))
                .filter(r -> filters.get("bookId") == null ||
                        r.getBook().getId().toString().equals(filters.get("bookId")))
                .filter(r -> filters.get("status") == null ||
                        r.getStatus().equals(filters.get("status")))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) reservationRepository.findAll().stream()
                .filter(r -> filters.get("id") == null ||
                        r.getId().toString().equals(filters.get("id")))
                .filter(r -> filters.get("userId") == null ||
                        r.getUser().getId().toString().equals(filters.get("userId")))
                .filter(r -> filters.get("bookId") == null ||
                        r.getBook().getId().toString().equals(filters.get("bookId")))
                .filter(r -> filters.get("status") == null ||
                        r.getStatus().equals(filters.get("status")))
                .count();
    }

    @Override
    public ReservationModel findById(int id) {
        return reservationRepository.findById(id).orElse(null);
    }

    @Override
    public List<ReservationModel> findByField(String field, Object value) {
        switch (field) {
            case "userId":
                return reservationRepository.findByUserId((int) value);
            case "bookId":
                return reservationRepository.findByBookId((int) value);
            case "status":
                return reservationRepository.findByStatus(value.toString());
            default:
                return List.of();
        }
    }

    @Override
    public ReservationModel add(ReservationModel reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public ReservationModel update(ReservationModel reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void delete(int id) {
        reservationRepository.deleteById(id);
    }
}