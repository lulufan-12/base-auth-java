package online.luismartinsdev.auth.features.user.authority.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
public class CreateAuthorityDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = -6870316149219989747L;

  @NotBlank
  @Size(min = 3, max = 50)
  protected String name;

  public String getName() {
    return name == null ? null : name.toUpperCase();
  }

}
