package online.luismartinsdev.auth.features.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(
    @NotBlank @Size(max = 50) String name,
    @NotBlank @Size(max = 16) String username,
    @NotBlank @Size(min = 6, max = 20) String password,
    @NotBlank @Email @Size(max = 100) String email,
    @NotNull Long roleId
) {}
