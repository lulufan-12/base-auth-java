package online.luismartinsdev.auth.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandlers {

  @ExceptionHandler(ApiException.class)
  public ResponseEntity<ErrorDTO> handleApiException(ApiException exception) {
    ErrorDTO dto = new ErrorDTO(exception.getMessage(), exception.getStatus(), exception.getData());
    return new ResponseEntity<>(dto, exception.getStatus());
  }

  @ExceptionHandler(ApiRuntimeException.class)
  public ResponseEntity<ErrorDTO> handleApiRuntimeException(ApiException exception) {
    ErrorDTO dto = new ErrorDTO(exception.getMessage(), exception.getStatus(), exception.getData());
    return new ResponseEntity<>(dto, exception.getStatus());
  }

}
