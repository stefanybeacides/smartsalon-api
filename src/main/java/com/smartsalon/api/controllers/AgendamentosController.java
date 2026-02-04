package com.smartsalon.api.controllers;

import com.smartsalon.api.dtos.AgendamentoDTO;
import com.smartsalon.api.entities.Agendamento;
import com.smartsalon.api.services.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/agendamentos")
@RequiredArgsConstructor
public class AgendamentosController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody AgendamentoDTO dto) {
        Agendamento agendamento = agendamentoService.criarAgendamento(
                dto.getClienteId(),
                dto.getServicoId(),
                dto.getDataHora()
        );
        if (agendamento == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Não foi possível criar o agendamento. Verifique se a data é futura, cliente e serviço existem e não há conflito de horário.");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(agendamento));
    }

    @GetMapping
    public ResponseEntity<List<AgendamentoDTO>> listarTodos() {
        List<AgendamentoDTO> agendamentos = agendamentoService.listarTodos()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(agendamentos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoDTO> buscarPorId(@PathVariable Long id) {
        Agendamento agendamento = agendamentoService.buscarPorId(id);
        if (agendamento == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(toDTO(agendamento));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelar(@PathVariable Long id) {
        Agendamento agendamento = agendamentoService.cancelarAgendamento(id);
        if (agendamento == null) {
            return ResponseEntity.notFound().build();
        }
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
