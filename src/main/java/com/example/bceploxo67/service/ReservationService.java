package com.example.bceploxo67.service;

import com.example.bceploxo67.model.ReservationModel;
import java.util.List;
import java.util.Map;

public interface ReservationService {
    List<ReservationModel> findAll();
    List<ReservationModel> findAll(int page, int size, Map<String, String> filters);
    int count(Map<String, String> filters);
    ReservationModel findById(int id);
    List<ReservationModel> findByField(String field, Object value);
    ReservationModel add(ReservationModel reservation);
    ReservationModel update(ReservationModel reservation);
    void delete(int id);
}