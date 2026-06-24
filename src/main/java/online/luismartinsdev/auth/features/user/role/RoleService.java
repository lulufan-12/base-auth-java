package online.luismartinsdev.auth.features.user.role;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.exception.ApiException;
import online.luismartinsdev.auth.features.user.authority.AuthorityEntity;
import online.luismartinsdev.auth.features.user.authority.AuthorityService;
import online.luismartinsdev.auth.features.user.role.dto.CreateRoleDTO;
import online.luismartinsdev.auth.features.user.role.dto.UpdateAuthorityListDTO;
import online.luismartinsdev.auth.features.user.role.dto.UpdateRoleDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.apache.commons.lang.ObjectUtils.defaultIfNull;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@AllArgsConstructor
public class RoleService {

  private RoleJpaRepository repository;
  private AuthorityService authorityService;

  public Page<?> findAllPaginated(Pageable pageable) {
    return repository.findAll(pageable);
  }

  public RoleEntity findById(Long id) throws ApiException {
    return repository.findById(id).orElseThrow(() -> new ApiException("Role not found", NOT_FOUND, null));
  }

  @Transactional
  public Long create(@Valid CreateRoleDTO dto) throws ApiException {
    validateRoleName(dto.getName());
    RoleEntity role = new RoleEntity();
    role.setName(dto.getName());
    return repository.save(role).getId();
  }

  @Transactional
  public void update(Long id, @Valid UpdateRoleDTO dto) throws ApiException {
    validateRoleName(dto.getName());
    RoleEntity role = findById(id);
    role.setName((String) defaultIfNull(dto.getName().toUpperCase(), role.getName()));
    repository.save(role);
  }

  @Transactional
  public void updateAuthorityList(Long id, @Valid UpdateAuthorityListDTO dto) throws ApiException {
    RoleEntity role = findById(id);
    Set<Long> targetIds = dto.getAuthorityIds();
    role.getAuthorities().removeIf(authority -> !targetIds.contains(authority.getId()));
    Set<Long> remainingIds = role.getAuthorities().stream()
        .map(AuthorityEntity::getId)
        .collect(Collectors.toSet());

    Set<Long> newIds = targetIds.stream()
        .filter(newId -> !remainingIds.contains(newId))
        .collect(Collectors.toSet());

    if (!newIds.isEmpty()) {
      List<AuthorityEntity> newAuthorities = authorityService.findAllById(newIds);
      if (newAuthorities != null && !newAuthorities.isEmpty()) {
        role.getAuthorities().addAll(newAuthorities);
      }
    }

    repository.save(role);
  }

  private void validateRoleName(String name) throws ApiException {
    if (repository.findByNameIgnoreCase(name).isPresent()) {
      throw new ApiException("Role already exists", CONFLICT, null);
    }
  }
}
