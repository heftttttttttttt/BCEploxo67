package com.example.bceploxo67.config;

import com.example.bceploxo67.model.UserModel;
import com.example.bceploxo67.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("admin").isEmpty()) {
            UserModel admin = new UserModel();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setFirstName("Админ");
            admin.setMiddleName("");
            admin.setLastName("Админов");
            admin.setIdRole(1);
            admin.setBirthDate(LocalDate.of(1990, 1, 1));
            admin.setPhone("+7 900 000-00-00");
            admin.setStatus("Активен");
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("librarian").isEmpty()) {
            UserModel librarian = new UserModel();
            librarian.setUsername("librarian");
            librarian.setPassword("lib123");
            librarian.setFirstName("Мария");
            librarian.setMiddleName("Петровна");
            librarian.setLastName("Библиотекарева");
            librarian.setIdRole(3);
            librarian.setBirthDate(LocalDate.of(1985, 5, 5));
            librarian.setPhone("+7 900 222-22-22");
            librarian.setStatus("Активен");
            userRepository.save(librarian);
        }

        if (userRepository.findByUsername("reader").isEmpty()) {
            UserModel reader = new UserModel();
            reader.setUsername("reader");
            reader.setPassword("reader123");
            reader.setFirstName("Иван");
            reader.setMiddleName("Иванович");
            reader.setLastName("Читатель");
            reader.setIdRole(2);
            reader.setBirthDate(LocalDate.of(2000, 1, 1));
            reader.setPhone("+7 900 111-11-11");
            reader.setStatus("Активен");
            userRepository.save(reader);
        }
    }
}