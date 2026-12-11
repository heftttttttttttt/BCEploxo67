package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Автор книги")
public class AuthorDto {

    @Schema(description = "ID автора", example = "1")
    private Integer id;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100)
    @Schema(description = "Имя", example = "Лев")
    private String firstName;

    @Size(max = 100)
    @Schema(description = "Отчество", example = "Николаевич")
    private String middleName;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Schema(description = "Фамилия", example = "Толстой")
    private String lastName;

    @Schema(description = "Дата рождения", example = "1828-09-09")
    private LocalDate birthDate;

    @Schema(description = "Дата смерти", example = "1910-11-20")
    private LocalDate dieDate;

    @Schema(description = "Биография")
    private String biography;

    @Schema(description = "Ссылка на фото", example = "/images/authors/tolstoy.jpg")
    private String imageUrl;

    public AuthorDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public LocalDate getDieDate() { return dieDate; }
    public void setDieDate(LocalDate dieDate) { this.dieDate = dieDate; }
    public String getBiography() { return biography; }
    public void setBiography(String biography) { this.biography = biography; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}