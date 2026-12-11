package com.example.bceploxo67.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class UserModel implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Integer id;

    @NotBlank(message = "Логин обязателен")
    @Size(min = 3, max = 50)
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @NotBlank(message = "Пароль обязателен")
    @Size(min = 6, max = 255)
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Имя обязательно")
    @Size(max = 100)
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Size(max = 100)
    @Column(name = "middle_name", length = 100)
    private String middleName;

    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100)
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @NotNull(message = "Укажите роль")
    @Column(name = "id_role", nullable = false)
    private Integer idRole;

    @Past(message = "Дата рождения должна быть в прошлом")
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Pattern(regexp = "^[0-9+\\-() ]{5,20}$", message = "Телефон: 5-20 цифр/символов")
    @Column(length = 20)
    private String phone;

    @Pattern(regexp = "Заблокирован|Активен", message = "Статус: 'Заблокирован' или 'Активен'")
    @Column(length = 20)
    private String status;

    public UserModel() { }

    public UserModel(Integer id, String username, String password,
                     String firstName, String middleName, String lastName,
                     Integer idRole, LocalDate birthDate, String phone, String status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.idRole = idRole;
        this.birthDate = birthDate;
        this.phone = phone;
        this.status = status;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (idRole != null && idRole == 1) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"));
        }
        if (idRole != null && idRole == 3) {
            return List.of(new SimpleGrantedAuthority("ROLE_LIBRARIAN"));
        }
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return !"Заблокирован".equalsIgnoreCase(status); }

    public Integer getId() { return id; }
    @Override public String getUsername() { return username; }
    @Override public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getLastName() { return lastName; }
    public Integer getIdRole() { return idRole; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getPhone() { return phone; }
    public String getStatus() { return status; }

    public void setId(Integer id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setIdRole(Integer idRole) { this.idRole = idRole; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setStatus(String status) { this.status = status; }
}