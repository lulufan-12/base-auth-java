package online.luismartinsdev.auth.features.user.authority;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.exception.ApiException;
import online.luismartinsdev.auth.features.user.authority.dto.CreateAuthorityDTO;
import online.luismartinsdev.auth.features.user.authority.dto.UpdateAuthorityDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

import static org.apache.commons.lang.ObjectUtils.defaultIfNull;
import static org.springframework.http.HttpStatus.*;

@Service
@AllArgsConstructor
public class AuthorityService {

  private AuthorityJpaRepository repository;

  public Page<?> findAllPaginated(Pageable pageable) {
    return repository.findAll(pageable);
  }

  public AuthorityEntity findById(Long id) throws ApiException {
    return repository.findById(id).orElseThrow(() -> new ApiException("Authority not found", NOT_FOUND, null));
  }

  @Transactional
  public Long create(@Valid CreateAuthorityDTO dto) throws ApiException {
    validateAuthorityName(dto.getName());
    AuthorityEntity authority = new AuthorityEntity();
    authority.setName(dto.getName());
    return repository.save(authority).getId();
  }

  @Transactional
  public void update(Long id, @Valid UpdateAuthorityDTO dto) throws ApiException {
    AuthorityEntity authority = findById(id);
    validateAuthorityName(dto.getName());
    authority.setName((String) defaultIfNull(dto.getName().toUpperCase(), authority.getName()));
    repository.save(authority);
  }

  private void validateAuthorityName(String name) throws ApiException {
    if (repository.findByNameIgnoreCase(name).isPresent()) {
      throw new ApiException("Authority already exists", CONFLICT, null);
    }
  }

  public List<AuthorityEntity> findAllById(Set<Long> ids) {
    return repository.findAllById(ids);
  }
}
