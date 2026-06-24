package online.luismartinsdev.auth.features.user.role.dto;

import java.io.Serial;

public class UpdateRoleDTO extends CreateRoleDTO {

  @Serial
  private static final long serialVersionUID = 1856267316738925690L;

  public UpdateRoleDTO(String name) {
    super(name);
  }
}
