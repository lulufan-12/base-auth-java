package online.luismartinsdev.auth.features.user;

import lombok.AllArgsConstructor;
import online.luismartinsdev.auth.features.user.dto.PasswordUpdateDTO;
import online.luismartinsdev.auth.features.user.dto.UserCreateDTO;
import online.luismartinsdev.auth.features.user.dto.UserResponseDTO;
import online.luismartinsdev.auth.features.user.dto.UserUpdateDTO;
import online.luismartinsdev.auth.features.user.role.RoleEntity;
import online.luismartinsdev.auth.features.user.role.RoleJpaRepository;
import online.luismartinsdev.auth.utils.SessionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
public class UserService implements SessionUtils {

  private UserJpaRepository repository;
  private RoleJpaRepository roleRepository;
  private PasswordEncoder encoder;

  @Transactional(readOnly = true)
  public Page<UserResponseDTO> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(this::toResponseDTO);
  }

  @Transactional(readOnly = true)
  public UserResponseDTO findById(Long id) {
    return repository.findById(id)
        .map(this::toResponseDTO)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));
  }

  @Transactional
  public UserResponseDTO create(UserCreateDTO dto) {
    validateUniqueFieldsForCreation(dto);

    RoleEntity role = roleRepository.findById(dto.roleId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Perfil não encontrado."));

    UserEntity user = new UserEntity();
    user.setName(dto.name());
    user.setUsername(dto.username());
    user.setEmail(dto.email());
    user.setPassword(encoder.encode(dto.password()));
    user.setRole(role);

    return toResponseDTO(repository.save(user));
  }

  @Transactional
  public UserResponseDTO update(Long id, UserUpdateDTO dto) {
    UserEntity user = repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));

    validateUniqueFieldsForUpdate(id, dto);

    RoleEntity role = roleRepository.findById(dto.roleId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Perfil não encontrado."));

    user.setName(dto.name());
    user.setUsername(dto.username());
    user.setEmail(dto.email());
    user.setRole(role);

    return toResponseDTO(repository.save(user));
  }

  @Transactional
  public void updatePassword(PasswordUpdateDTO dto) {
    UserEntity user = repository.findById(1L)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));

    if (!encoder.matches(dto.currentPassword(), user.getPassword())) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A senha atual está incorreta.");
    }

    user.setPassword(encoder.encode(dto.newPassword()));
    repository.save(user);
  }

  private void validateUniqueFieldsForCreation(UserCreateDTO dto) {
    if (repository.existsByUsername(dto.username())) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Este nome de usuário já está em uso.");
    }
    if (repository.existsByEmail(dto.email())) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Este e-mail já está em uso.");
    }
  }

  private void validateUniqueFieldsForUpdate(Long id, UserUpdateDTO dto) {
    if (repository.existsByUsernameAndIdNot(dto.username(), id)) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Este nome de usuário já está em uso.");
    }
    if (repository.existsByEmailAndIdNot(dto.email(), id)) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Este e-mail já está em uso.");
    }
  }

  private UserResponseDTO toResponseDTO(UserEntity user) {
    return new UserResponseDTO(
        user.getId(),
        user.getName(),
        user.getUsername(),
        user.getEmail(),
        user.getRole() != null ? user.getRole().getName() : null
    );
  }
}
