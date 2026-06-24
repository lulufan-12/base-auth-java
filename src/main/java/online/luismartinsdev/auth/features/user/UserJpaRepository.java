package online.luismartinsdev.auth.features.user;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

  Optional<UserEntity> findByUsername(String username);
  boolean existsByUsername(String username);
  boolean existsByEmail(String email);
  boolean existsByUsernameAndIdNot(String username, Long id);
  boolean existsByEmailAndIdNot(String email, Long id);
  @Query(value = "SELECT u FROM User u LEFT JOIN FETCH u.role",
      countQuery = "SELECT count(u) FROM User u")
  Page<UserEntity> findAll(Pageable pageable);

}
