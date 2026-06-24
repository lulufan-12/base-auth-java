package online.luismartinsdev.auth.features.user.role.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

@Data
public class UpdateAuthorityListDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = 5992780049275349845L;

  @NotNull
  private Set<Long> authorityIds;

}
