package com.Sohaibbadaha.Login.auth;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    public ResponseEntity<?> register(@RequestBody @Valid RegistrationRequest request){
        authService.registar(request);
        return ResponseEntity.accepted().build();
    }

}
