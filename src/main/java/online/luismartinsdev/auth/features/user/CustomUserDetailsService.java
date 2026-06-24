package online.luismartinsdev.auth.features.user;

import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private UserJpaRepository repository;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    UserEntity user = repository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    return mapCustomUserToUserDetails(user);
  }

  private UserDetails mapCustomUserToUserDetails(UserEntity user) {
    Set<SimpleGrantedAuthority> authorities = user.getRole().getAuthorities().stream()
        .map(auth -> new SimpleGrantedAuthority(auth.getName()))
        .collect(Collectors.toSet());
    return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities);
  }
}
