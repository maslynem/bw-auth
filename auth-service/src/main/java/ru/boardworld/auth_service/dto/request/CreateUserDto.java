package ru.boardworld.auth_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserDto {
    @NotBlank(message = "username обязателен")
    @Size(min = 3, max = 50, message = "username должен быть от 3 до 50 символов")
    private String username;

    @NotBlank(message = "displayedName обязателен")
    @Size(min = 3, max = 50, message = "displayedName должен быть от 3 до 50 символов")
    private String displayedName;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    private String email;

    @NotBlank(message = "password обязателен")
    @Size(min = 6, message = "password должен содержать минимум 6 символов")
    private String password;
}
