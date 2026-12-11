package com.example.bceploxo67.config;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Library Riegel API",
                version = "1.0.0",
                description = "REST API библиотеки Ригель: книги, авторы, жанры, издательства, копии, пользователи, выдачи, брони, штрафы",
                contact = @Contact(
                        name = "Library Riegel",
                        email = "library@riegel.ru"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Локальный сервер")
        }
)
public class OpenApiConfig {
}