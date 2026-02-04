package com.smartsalon.api.controllers;

import com.smartsalon.api.dtos.ClientesDTO;
import com.smartsalon.api.entities.Clientes;
import com.smartsalon.api.services.ClientesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClientesController {

    private final ClientesService clientesService;

    @PostMapping
    public ResponseEntity<ClientesDTO> salvar(@RequestBody ClientesDTO dto) {
        Clientes cliente = toEntity(dto);
        Clientes salvo = clientesService.salvar(cliente);
        return ResponseEntity.ok(toDTO(salvo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientesDTO> buscarPorId(@PathVariable Long id) {
        Clientes cliente = clientesService.buscarPorId(id);
        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toDTO(cliente));
    }

    @GetMapping
    public ResponseEntity<List<ClientesDTO>> listarTodos() {
        List<ClientesDTO> clientes = clientesService.listarTodos()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clientes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientesDTO> atualizar(@PathVariable Long id, @RequestBody ClientesDTO dto) {
        Clientes atualizado = clientesService.atualizar(id, toEntity(dto));
        if (atualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toDTO(atualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clientesService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // Conversões entre DTO e Entity
    private ClientesDTO toDTO(Clientes cliente) {
        ClientesDTO dto = new ClientesDTO();
        dto.setId(cliente.getId());
        dto.setNome(cliente.getNome());
        dto.setEmail(cliente.getEmail());
        dto.setTelefone(cliente.getTelefone());
        return dto;
    }

    private Clientes toEntity(ClientesDTO dto) {
        Clientes cliente = new Clientes();
        cliente.setId(dto.getId());
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        return cliente;
    }
}
