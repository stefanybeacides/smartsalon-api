package com.smartsalon.api.controllers;

import com.smartsalon.api.dtos.AuthResponse;
import com.smartsalon.api.dtos.LoginRequest;
import com.smartsalon.api.dtos.RegistroClienteRequest;
import com.smartsalon.api.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Registro de clientes, login cliente e login administrador")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/registro")
    @Operation(summary = "Cadastrar cliente", description = "Registra um novo cliente. Retorna token JWT.")
    @SecurityRequirements
    public ResponseEntity<AuthResponse> registro(@Valid @RequestBody RegistroClienteRequest request) {
        AuthResponse response = authService.registrarCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    @Operation(summary = "Login cliente", description = "Autentica cliente por email e senha. Retorna token JWT (Bearer).")
    @SecurityRequirements
    public ResponseEntity<AuthResponse> loginCliente(@RequestBody LoginRequest request) {
        AuthResponse response = authService.loginCliente(request.getEmail(), request.getSenha());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/admin/login")
    @Operation(summary = "Login administrador", description = "Autentica administrador com credenciais fixas. Retorna token JWT (Bearer).")
    @SecurityRequirements
    public ResponseEntity<AuthResponse> loginAdmin(@RequestBody LoginRequest request) {
        AuthResponse response = authService.loginAdmin(request.getEmail(), request.getSenha());
        return ResponseEntity.ok(response);
    }
}
