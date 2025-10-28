package com.Sohaibbadaha.Login.auth;

import com.Sohaibbadaha.Login.Email.EmailService;
import com.Sohaibbadaha.Login.Email.EmailTemplateName;
import com.Sohaibbadaha.Login.Security.JwtService;
import com.Sohaibbadaha.Login.User.*;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenRepo tokenRepo;
    private final EmailService emailService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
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

    public AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest) {

        var auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authenticationRequest.getEmail(),authenticationRequest.getPassword())
        );
        var claims = new HashMap<String , Object>();
        var user = ((User)auth.getPrincipal());
        claims.put("fullname",user.fullname());
        var jwtToken = jwtService.generateToken(claims,user);
        return AuthenticationResponse.builder().token(jwtToken).email(authenticationRequest.getEmail()).build();
    }

    public void activate(String token) throws MessagingException {
        Token savedToken = tokenRepo.findByToken(token)
                .orElseThrow(()-> new RuntimeException("invalid token"));
        if (LocalDateTime.now().isAfter(savedToken.getExpiresat())){
            sendValidationEmail(savedToken.getUser());
            throw new RuntimeException("Activation token has expired .A new token has been sent");
        }
        var user = userRepo.findById(savedToken.getUser().getId())
        .orElseThrow(()-> new UsernameNotFoundException("User not found"));
        user.setEnable(true);
        userRepo.save(user);
        savedToken.setValidatedat(LocalDateTime.now());
        tokenRepo.save(savedToken);
    }
}
