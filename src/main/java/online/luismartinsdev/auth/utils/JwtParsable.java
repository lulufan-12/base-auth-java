package online.luismartinsdev.auth.utils;

import org.springframework.http.HttpHeaders;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.context.request.ServletWebRequest;

public interface JwtParsable {

  String BEARER = "Bearer ";

  default Jwt getJwt(ServletWebRequest request) {
    String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
    if (authHeader == null || authHeader.isBlank()) {
      return null;
    }
    String jwtToken = authHeader.replaceFirst(BEARER, "");
    return Jwt.withTokenValue(jwtToken).build();
  }

  default String getClaim() {
    return "";
  }



}
