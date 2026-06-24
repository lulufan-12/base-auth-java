package online.luismartinsdev.auth.features.user.role;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {

  Optional<RoleEntity> findByNameIgnoreCase(String name);

}
