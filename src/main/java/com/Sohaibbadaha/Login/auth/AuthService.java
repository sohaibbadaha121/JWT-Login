package com.Sohaibbadaha.Login.auth;

import com.Sohaibbadaha.Login.Email.EmailService;
import com.Sohaibbadaha.Login.Email.EmailTemplateName;
import com.Sohaibbadaha.Login.User.*;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenRepo tokenRepo;
    private final EmailService emailService;
    private String activationUrl ="http://localhost:4200/activate-account";



    public void registar(RegistrationRequest request) throws MessagingException {

        var userRole = roleRepo.findByName("USER")
                .orElseThrow( () ->new IllegalStateException("ROLE USER was not initialized"));
        User user =new User();
        user.setFirstname(request.getFirstname());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAccountlocked(false);
        user.setEnable(false);
        user.setRoles(List.of(userRole));
        userRepo.save(user);

        sendValidationEmail(user);

    }

    private void sendValidationEmail(User user) throws MessagingException {

        String newToken = generateAndSaveToken(user).toString();

        emailService.sendEmail(
                user.getEmail(),
                user.fullname(),
                EmailTemplateName.ACTIVATE_ACCOUNT,
                activationUrl,
                newToken,
                "Account activation"
        );
    }

    private Object generateAndSaveToken(User user) {

        String Tokeng = generateToken(6);
        Token token = new Token();
        token.setToken(Tokeng);
        token.setCreatedat(LocalDateTime.now());
        token.setExpiresat(LocalDateTime.now().plusMinutes(15));
        token.setUser(user);
        tokenRepo.save(token);
        return Tokeng;

    }

    private String generateToken(int length) {
        String characters = "0123456789";
        StringBuilder codeBulider = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i=0 ;i <length ;i ++){
            int randomIndex =secureRandom.nextInt(characters.length());
            codeBulider.append(characters.charAt(randomIndex));
        }
        return codeBulider.toString();
    }
}
