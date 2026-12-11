package com.example.bceploxo67.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Издательство")
public class PublisherDto {

    @Schema(description = "ID издательства", example = "1")
    private Integer id;

    @NotBlank(message = "Название издательства обязательно")
    @Size(max = 200)
    @Schema(description = "Название", example = "Эксмо")
    private String name;

    @Pattern(regexp = "^[0-9+\\-() ]{5,20}$", message = "Телефон: 5-20 символов")
    @Schema(description = "Телефон", example = "+7 495 123-45-67")
    private String phone;

    public PublisherDto() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}