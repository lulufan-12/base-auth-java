package online.luismartinsdev.auth.features.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PasswordUpdateDTO(
    @NotBlank String currentPassword,
    @NotBlank @Size(min = 6, max = 20) String newPassword
) {}
