package com.Sohaibbadaha.Login.Security;

import com.Sohaibbadaha.Login.User.UserRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDS implements UserDetailsService {
    private final UserRepo userRepo;

    public UserDS(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String useremail) throws UsernameNotFoundException {
        return userRepo.findByEmail(useremail)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

    }
}
