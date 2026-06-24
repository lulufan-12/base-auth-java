package online.luismartinsdev.auth.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class ErrorDTO implements Serializable {

  private String message;
  private HttpStatusCode status;
  private Object data;

}
