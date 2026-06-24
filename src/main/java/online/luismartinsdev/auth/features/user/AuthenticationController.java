package online.luismartinsdev.auth.features.user;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.features.user.dto.PasswordUpdateDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/authentication")
public class AuthenticationController {

  private UserService service;

  @GetMapping("/login")
  public String loginPage() {
    return "login";
  }

  @GetMapping("/change-password")
  public String changePasswordPage() {
    return "change-password";
  }

  @PostMapping("/change-password")
  @PreAuthorize("isAuthenticated()")
  public ResponseEntity<Void> changePassword(@RequestBody @Valid PasswordUpdateDTO dto) {
    service.updatePassword(dto);
    return ResponseEntity.noContent().build();
  }

}
