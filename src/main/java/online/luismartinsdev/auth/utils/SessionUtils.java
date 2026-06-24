package online.luismartinsdev.auth.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import static java.util.Objects.nonNull;

public interface SessionUtils {

  default Long getUserId() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    if (nonNull(authentication) && authentication.getPrincipal() instanceof Jwt jwt) {
      return jwt.getClaim("id");
    }
    return null;
  }

}
