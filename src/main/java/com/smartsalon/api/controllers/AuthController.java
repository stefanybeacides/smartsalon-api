package com.smartsalon.api.controllers;

import com.smartsalon.api.dtos.AuthResponse;
import com.smartsalon.api.dtos.LoginRequest;
import com.smartsalon.api.dtos.RegistroClienteRequest;
import com.smartsalon.api.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@Valid @RequestBody RegistroClienteRequest request) {
        AuthResponse response = authService.registrarCliente(request);
        if (response == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Email já cadastrado.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginCliente(@RequestBody LoginRequest request) {
        AuthResponse response = authService.loginCliente(request.getEmail(), request.getSenha());
        if (response == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou senha inválidos.");
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/admin/login")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginRequest request) {
        AuthResponse response = authService.loginAdmin(request.getEmail(), request.getSenha());
        if (response == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciais de administrador inválidas.");
        }
        return ResponseEntity.ok(response);
    }
}
