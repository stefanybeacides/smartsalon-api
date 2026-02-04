package com.smartsalon.api.services;

import com.smartsalon.api.dtos.AuthResponse;
import com.smartsalon.api.dtos.RegistroClienteRequest;
import com.smartsalon.api.entities.Clientes;
import com.smartsalon.api.exceptions.CredenciaisInvalidasException;
import com.smartsalon.api.exceptions.EmailJaCadastradoException;
import com.smartsalon.api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final ClientesService clientesService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    private static final String ROLE_CLIENTE = "CLIENTE";
    private static final String ROLE_ADMIN = "ADMIN";

    public AuthResponse registrarCliente(RegistroClienteRequest request) {
        if (clientesService.buscarPorEmail(request.getEmail()) != null) {
            throw new EmailJaCadastradoException(request.getEmail());
        }
        Clientes cliente = new Clientes();
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());
        cliente.setSenha(passwordEncoder.encode(request.getSenha()));
        Clientes salvo = clientesService.salvar(cliente);
        String token = jwtService.gerarToken(salvo.getEmail(), ROLE_CLIENTE);
        return AuthResponse.builder()
                .token(token)
                .tipo("Bearer")
                .id(salvo.getId())
                .email(salvo.getEmail())
                .nome(salvo.getNome())
                .role(ROLE_CLIENTE)
                .build();
    }

    public AuthResponse loginCliente(String email, String senha) {
        Clientes cliente = clientesService.buscarPorEmail(email);
        if (cliente == null || cliente.getSenha() == null) {
            throw new CredenciaisInvalidasException("Email ou senha inválidos.");
        }
        if (!passwordEncoder.matches(senha, cliente.getSenha())) {
            throw new CredenciaisInvalidasException("Email ou senha inválidos.");
        }
        String token = jwtService.gerarToken(cliente.getEmail(), ROLE_CLIENTE);
        return AuthResponse.builder()
                .token(token)
                .tipo("Bearer")
                .id(cliente.getId())
                .email(cliente.getEmail())
                .nome(cliente.getNome())
                .role(ROLE_CLIENTE)
                .build();
    }

    public AuthResponse loginAdmin(String email, String senha) {
        if (!adminEmail.equalsIgnoreCase(email) || !adminPassword.equals(senha)) {
            throw new CredenciaisInvalidasException("Credenciais de administrador inválidas.");
        }
        String token = jwtService.gerarToken(adminEmail, ROLE_ADMIN);
        return AuthResponse.builder()
                .token(token)
                .tipo("Bearer")
                .id(null)
                .email(adminEmail)
                .nome("Administrador")
                .role(ROLE_ADMIN)
                .build();
    }
}
