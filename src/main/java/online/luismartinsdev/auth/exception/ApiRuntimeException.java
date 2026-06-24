package online.luismartinsdev.auth.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.http.HttpStatusCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper=false)
public class ApiRuntimeException extends RuntimeException {

  private String message;
  private HttpStatusCode status;
  private Object data;

}
