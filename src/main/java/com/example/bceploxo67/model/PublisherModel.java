package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "publisher")
public class PublisherModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_publisher")
    private Integer id;

    @NotBlank(message = "Название издательства обязательно")
    @Size(max = 200)
    @Column(nullable = false, unique = true, length = 200)
    private String name;

    @Pattern(regexp = "^[0-9+\\-() ]{5,20}$",
            message = "Телефон: 5-20 цифр/символов")
    @Column(unique = true, length = 20)
    private String phone;

    public PublisherModel() { }

    public PublisherModel(Integer id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setId(Integer id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
}