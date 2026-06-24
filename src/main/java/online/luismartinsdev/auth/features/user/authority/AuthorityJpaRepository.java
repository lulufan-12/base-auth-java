package online.luismartinsdev.auth.features.user.authority;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorityJpaRepository extends JpaRepository<AuthorityEntity, Long> {

  Optional<AuthorityEntity> findByNameIgnoreCase(String name);

}
