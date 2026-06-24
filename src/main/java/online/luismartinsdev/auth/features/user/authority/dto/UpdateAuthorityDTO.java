package online.luismartinsdev.auth.features.user.authority.dto;

import java.io.Serial;

public class UpdateAuthorityDTO extends CreateAuthorityDTO {

  @Serial
  private static final long serialVersionUID = 1856267316738925690L;

  public UpdateAuthorityDTO(String name) {
    super(name);
  }
}
