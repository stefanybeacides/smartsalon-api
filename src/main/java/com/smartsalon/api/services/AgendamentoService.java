package com.smartsalon.api.services;

import com.smartsalon.api.entities.Agendamento;
import com.smartsalon.api.entities.Clientes;
import com.smartsalon.api.entities.Servico;
import com.smartsalon.api.entities.enums.StatusAgendamento;
import com.smartsalon.api.repositories.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClientesService clientesService;
    private final ServicoService servicoService;

    public Agendamento criarAgendamento(Long clienteId, Long servicoId, LocalDateTime dataHora) {

        if (dataHora.isBefore(LocalDateTime.now())) {
            return null;
        }

        Clientes cliente = clientesService.buscarPorId(clienteId);
        Servico servico = servicoService.buscarPorId(servicoId);

        if (cliente == null || servico == null) {
            return null;
        }

        LocalDateTime inicio = dataHora;
        LocalDateTime fim = dataHora.plusMinutes(servico.getDuracao());

        boolean existeConflito =
                agendamentoRepository.existsByDataHoraBetween(inicio, fim);

        if (existeConflito) {
            return null;
        }

        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setServico(servico);
        agendamento.setDataHora(dataHora);
        agendamento.setStatus(StatusAgendamento.AGENDADO);

        return agendamentoRepository.save(agendamento);
    }

    public List<Agendamento> listarTodos() {
        return agendamentoRepository.findAll();
    }

    public Agendamento buscarPorId(Long id) {
        return agendamentoRepository.findById(id).orElse(null);
    }

    public Agendamento cancelarAgendamento(Long id) {
        Agendamento agendamento = buscarPorId(id);

        if (agendamento == null) {
            return null;
        }

        agendamento.setStatus(StatusAgendamento.CANCELADO);
        return agendamentoRepository.save(agendamento);
    }
}
