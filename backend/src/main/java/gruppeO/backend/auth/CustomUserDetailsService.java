package gruppeO.backend.auth;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserRepository;

@Service    
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> sepUser = userRepo.findByUsername(username);
        if (sepUser.isEmpty()) {
            throw new UsernameNotFoundException(username + "not found");
        }
        return org.springframework.security.core.userdetails.User.builder()
            .username(sepUser.get().getUsername())
            .password(sepUser.get().getPassword())
            .disabled(!sepUser.get().isOtpVerified())
            .roles("USER")
            .build();
    }
}
