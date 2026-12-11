package com.example.bceploxo67.service;

import com.example.bceploxo67.model.LoanModel;
import com.example.bceploxo67.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepository loanRepository;

    @Override
    public List<LoanModel> findAll() {
        return loanRepository.findAll();
    }

    @Override
    public List<LoanModel> findAll(int page, int size, Map<String, String> filters) {
        return loanRepository.findAll().stream()
                .filter(l -> filters.get("id") == null ||
                        l.getId().toString().equals(filters.get("id")))
                .filter(l -> filters.get("userId") == null ||
                        l.getUser().getId().toString().equals(filters.get("userId")))
                .filter(l -> filters.get("status") == null ||
                        l.getStatus().equals(filters.get("status")))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }

    @Override
    public int count(Map<String, String> filters) {
        return (int) loanRepository.findAll().stream()
                .filter(l -> filters.get("id") == null ||
                        l.getId().toString().equals(filters.get("id")))
                .filter(l -> filters.get("userId") == null ||
                        l.getUser().getId().toString().equals(filters.get("userId")))
                .filter(l -> filters.get("status") == null ||
                        l.getStatus().equals(filters.get("status")))
                .count();
    }

    @Override
    public LoanModel findById(int id) {
        return loanRepository.findById(id).orElse(null);
    }

    @Override
    public List<LoanModel> findByField(String field, Object value) {
        switch (field) {
            case "userId":
                return loanRepository.findByUserId((int) value);
            case "copyId":
                return loanRepository.findByCopyId((int) value);
            case "status":
                return loanRepository.findByStatus(value.toString());
            default:
                return List.of();
        }
    }

    @Override
    public LoanModel add(LoanModel loan) {
        return loanRepository.save(loan);
    }

    @Override
    public LoanModel update(LoanModel loan) {
        return loanRepository.save(loan);
    }

    @Override
    public void delete(int id) {
        loanRepository.deleteById(id);
    }
}