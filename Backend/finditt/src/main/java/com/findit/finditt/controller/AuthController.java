package com.findit.finditt.controller;



import com.findit.finditt.dto.LoginRequest;
import com.findit.finditt.dto.LoginResponse;
import com.findit.finditt.dto.RegisterRequest;
import com.findit.finditt.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(
                authService.register(request)
        );
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    )
    {
        return ResponseEntity.ok(authService.login(request));
    }
}
