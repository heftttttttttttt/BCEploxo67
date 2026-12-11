package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "author")
public class AuthorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_author")
    private Integer id;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100, message = "Не более 100 символов")
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Size(max = 100)
    @Column(name = "middle_name", length = 100)
    private String middleName;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Past(message = "Дата рождения должна быть в прошлом")
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Past(message = "Дата смерти должна быть в прошлом")
    @Column(name = "die_date")
    private LocalDate dieDate;

    @Column(columnDefinition = "TEXT")
    private String biography;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    public AuthorModel() { }

    public AuthorModel(Integer id, String firstName, String middleName,
                       String lastName, LocalDate birthDate,
                       LocalDate dieDate, String biography) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.dieDate = dieDate;
        this.biography = biography;
    }

    public Integer getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }
    public LocalDate getBirthDate() { return birthDate; }
    public LocalDate getDieDate() { return dieDate; }
    public String getBiography() { return biography; }
    public String getImageUrl() { return imageUrl; }

    public void setId(Integer id) { this.id = id; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public void setDieDate(LocalDate dieDate) { this.dieDate = dieDate; }
    public void setBiography(String biography) { this.biography = biography; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}