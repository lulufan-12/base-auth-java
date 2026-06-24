package online.luismartinsdev.auth.features.user.authority;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.exception.ApiException;
import online.luismartinsdev.auth.features.user.authority.dto.CreateAuthorityDTO;
import online.luismartinsdev.auth.features.user.authority.dto.UpdateAuthorityDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/authorities")
public class AuthorityResource {

  private AuthorityService service;

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public Page<?> findAllPaginated(Pageable pageable) {
    return service.findAllPaginated(pageable);
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public AuthorityEntity findById(@PathVariable Long id) throws ApiException {
    return service.findById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public Long create(@Valid @RequestBody CreateAuthorityDTO dto) throws ApiException {
    return service.create(dto);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public void update(@PathVariable Long id, @Valid @RequestBody UpdateAuthorityDTO dto) throws ApiException {
    service.update(id, dto);
  }
}
