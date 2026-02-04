package com.smartsalon.api.controllers;

import com.smartsalon.api.dtos.AgendamentoDTO;
import com.smartsalon.api.entities.Agendamento;
import com.smartsalon.api.services.AgendamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/agendamentos")
@RequiredArgsConstructor
@Tag(name = "Agendamentos", description = "Criação, listagem e cancelamento de agendamentos")
public class AgendamentosController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    @Operation(summary = "Criar agendamento", description = "Requer data futura. Cliente e serviço devem existir. Não permite conflito de horário.")
    public ResponseEntity<AgendamentoDTO> criar(@RequestBody AgendamentoDTO dto) {
        Agendamento agendamento = agendamentoService.criarAgendamento(
                dto.getClienteId(),
                dto.getServicoId(),
                dto.getDataHora()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(agendamento));
    }

    @GetMapping
    @Operation(summary = "Listar todos os agendamentos")
    public ResponseEntity<List<AgendamentoDTO>> listarTodos() {
        List<AgendamentoDTO> agendamentos = agendamentoService.listarTodos()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(agendamentos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar agendamento por ID")
    public ResponseEntity<AgendamentoDTO> buscarPorId(@PathVariable Long id) {
        Agendamento agendamento = agendamentoService.buscarPorId(id);
        return ResponseEntity.ok(toDTO(agendamento));
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar agendamento")
    public ResponseEntity<AgendamentoDTO> cancelar(@PathVariable Long id) {
        Agendamento agendamento = agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.ok(toDTO(agendamento));
    }

    private AgendamentoDTO toDTO(Agendamento agendamento) {
        AgendamentoDTO dto = new AgendamentoDTO();
        dto.setId(agendamento.getId());
        dto.setDataHora(agendamento.getDataHora());
        dto.setStatus(agendamento.getStatus());
        dto.setClienteId(agendamento.getCliente().getId());
        dto.setServicoId(agendamento.getServico().getId());
        dto.setNomeCliente(agendamento.getCliente().getNome());
        dto.setNomeServico(agendamento.getServico().getNomeServico());
        return dto;
    }
}
