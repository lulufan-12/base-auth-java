package online.luismartinsdev.auth.features.user;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.features.user.dto.UserCreateDTO;
import online.luismartinsdev.auth.features.user.dto.UserResponseDTO;
import online.luismartinsdev.auth.features.user.dto.UserUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.bind.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserResource {

  private final UserService service;

  @GetMapping
  @PreAuthorize("isAuthenticated()")
  public ResponseEntity<Page<UserResponseDTO>> findAll(@PageableDefault(size = 20) Pageable pageable) {
    return ResponseEntity.ok(service.findAll(pageable));
  }

  @GetMapping("/{id}")
  @PreAuthorize("isAuthenticated()")
  public ResponseEntity<UserResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(service.findById(id));
  }

  @PostMapping
  @PreAuthorize("hasAuthority('SCOPE_user:write')")
  public ResponseEntity<UserResponseDTO> create(@RequestBody @Valid UserCreateDTO dto) {
    return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
  }

  @PutMapping("/{id}")
  @PreAuthorize("isAuthenticated()")
  public ResponseEntity<UserResponseDTO> update(@PathVariable Long id, @RequestBody @Valid UserUpdateDTO dto) {
    return ResponseEntity.ok(service.update(id, dto));
  }

  @GetMapping("/me")
  @PreAuthorize("isAuthenticated()")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getLoggedUser(@AuthenticationPrincipal Jwt jwt) {
    if (jwt == null) {
      return Map.of("autenticado", false);
    }

    Map<String, Object> resposta = new HashMap<>();
    resposta.put("autenticado", true);
    resposta.put("username", jwt.getSubject());

    String nome = jwt.getClaimAsString("name");
    String email = jwt.getClaimAsString("email");

    resposta.put("nome", nome != null ? nome : "Usuário Cadastrado");
    resposta.put("email", email != null ? email : "sem-email@provedor.com");
    resposta.put("claims", jwt.getClaims());

    return resposta;
  }

}