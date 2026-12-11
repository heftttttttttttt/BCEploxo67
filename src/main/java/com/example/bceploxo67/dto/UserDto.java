package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Пользователь")
public class UserDto {

    @Schema(description = "ID пользователя", example = "1")
    private Integer id;

    @NotBlank(message = "Логин обязателен")
    @Size(min = 3, max = 50)
    @Schema(description = "Логин", example = "admin")
    private String username;

    @NotBlank(message = "Пароль обязателен")
    @Size(min = 6, max = 255)
    @Schema(description = "Пароль", example = "admin123")
    private String password;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100)
    @Schema(description = "Имя", example = "Иван")
    private String firstName;

    @Size(max = 100)
    @Schema(description = "Отчество", example = "Иванович")
    private String middleName;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Schema(description = "Фамилия", example = "Иванов")
    private String lastName;

    @NotNull(message = "Укажите роль")
    @Schema(description = "ID роли (1-админ, 2-читатель, 3-библиотекарь)", example = "1")
    private Integer idRole;

    @Schema(description = "Дата рождения", example = "1990-01-01")
    private LocalDate birthDate;

    @Pattern(regexp = "^[0-9+\\-() ]{5,20}$", message = "Телефон: 5-20 символов")
    @Schema(description = "Телефон", example = "+7 900 123-45-67")
    private String phone;

    @Pattern(regexp = "Заблокирован|Активен", message = "Статус: 'Заблокирован' или 'Активен'")
    @Schema(description = "Статус", example = "Активен")
    private String status;

    public UserDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Integer getIdRole() { return idRole; }
    public void setIdRole(Integer idRole) { this.idRole = idRole; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}