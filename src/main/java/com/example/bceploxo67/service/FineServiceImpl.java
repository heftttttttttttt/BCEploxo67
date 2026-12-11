package com.example.bceploxo67.service;

import com.example.bceploxo67.model.FineModel;
import com.example.bceploxo67.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepository fineRepository;

    @Override
    public List<FineModel> findAll() {
        return fineRepository.findAll();
    }

    @Override
    public List<FineModel> findAll(int page, int size, Map<String, String> filters) {
        return fineRepository.findAll().stream()
                .filter(f -> filters.get("id") == null ||
                        f.getId().toString().equals(filters.get("id")))
                .filter(f -> filters.get("loanId") == null ||
                        f.getLoan().getId().toString().equals(filters.get("loanId")))
                .filter(f -> filters.get("paid") == null ||
                        f.getPaid().toString().equals(filters.get("paid")))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) fineRepository.findAll().stream()
                .filter(f -> filters.get("id") == null ||
                        f.getId().toString().equals(filters.get("id")))
                .filter(f -> filters.get("loanId") == null ||
                        f.getLoan().getId().toString().equals(filters.get("loanId")))
                .filter(f -> filters.get("paid") == null ||
                        f.getPaid().toString().equals(filters.get("paid")))
                .count();
    }

    @Override
    public FineModel findById(int id) {
        return fineRepository.findById(id).orElse(null);
    }

    @Override
    public List<FineModel> findByField(String field, Object value) {
        switch (field) {
            case "loanId":
                return fineRepository.findByLoanId((int) value);
            case "paid":
                return fineRepository.findByPaid((boolean) value);
            default:
                return List.of();
        }
    }

    @Override
    public FineModel add(FineModel fine) {
        return fineRepository.save(fine);
    }

    @Override
    public FineModel update(FineModel fine) {
        return fineRepository.save(fine);
    }

    @Override
    public void delete(int id) {
        fineRepository.deleteById(id);
    }
}