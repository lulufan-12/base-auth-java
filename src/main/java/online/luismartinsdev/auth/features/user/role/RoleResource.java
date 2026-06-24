package online.luismartinsdev.auth.features.user.role;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.exception.ApiException;
import online.luismartinsdev.auth.features.user.role.dto.CreateRoleDTO;
import online.luismartinsdev.auth.features.user.role.dto.UpdateAuthorityListDTO;
import online.luismartinsdev.auth.features.user.role.dto.UpdateRoleDTO;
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
@RequestMapping("/api/roles")
public class RoleResource {

  private RoleService service;

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public Page<?> findAllPaginated(Pageable pageable) {
    return service.findAllPaginated(pageable);
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public RoleEntity findById(@PathVariable Long id) throws ApiException {
    return service.findById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public Long create(@Valid @RequestBody CreateRoleDTO dto) throws ApiException {
    return service.create(dto);
  }

  @PutMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public void update(@PathVariable Long id, @Valid @RequestBody UpdateRoleDTO dto) throws ApiException {
    service.update(id, dto);
  }

  @PutMapping("/{id}/authorities")
  @ResponseStatus(HttpStatus.OK)
  @PreAuthorize("isAuthenticated()")
  public void updateAuthorityList(@PathVariable Long id, @Valid @RequestBody UpdateAuthorityListDTO dto) throws ApiException {
    service.updateAuthorityList(id, dto);
  }
}
