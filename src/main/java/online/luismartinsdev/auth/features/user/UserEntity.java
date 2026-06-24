package online.luismartinsdev.auth.features.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import online.luismartinsdev.auth.features.user.role.RoleEntity;

@Data
@Table(name = "en_user")
@Entity(name = "User")
public class UserEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "user_id", nullable = false)
  private Long id;

  @Column(length = 50, nullable = false)
  private String name;

  @Column(length = 16, unique = true, nullable = false)
  private String username;

  @Column(length = 60, nullable = false)
  private String password;

  @Column(length = 100, unique = true, nullable = false)
  private String email;

  @ManyToOne(fetch = FetchType.EAGER, optional = false)
  @JoinTable(name = "re_user_role",
      joinColumns= @JoinColumn(name="user_id"),
      inverseJoinColumns= @JoinColumn(name="role_id"))
  private RoleEntity role;

}
