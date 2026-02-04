package com.smartsalon.api.services;

import com.smartsalon.api.entities.Agendamento;
import com.smartsalon.api.entities.Clientes;
import com.smartsalon.api.entities.Servico;
import com.smartsalon.api.entities.enums.StatusAgendamento;
import com.smartsalon.api.exceptions.AgendamentoInvalidoException;
import com.smartsalon.api.exceptions.RecursoNaoEncontradoException;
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
        if (dataHora == null || dataHora.isBefore(LocalDateTime.now())) {
            throw new AgendamentoInvalidoException("A data do agendamento deve ser futura.");
        }

        Clientes cliente = clientesService.buscarPorId(clienteId);
        Servico servico = servicoService.buscarPorId(servicoId);

        LocalDateTime inicio = dataHora;
        LocalDateTime fim = dataHora.plusMinutes(servico.getDuracao());
        boolean existeConflito = agendamentoRepository.existsByDataHoraBetween(inicio, fim);
        if (existeConflito) {
            throw new AgendamentoInvalidoException("Já existe um agendamento neste horário. Escolha outro horário.");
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
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Agendamento", id));
    }

    public Agendamento cancelarAgendamento(Long id) {
        Agendamento agendamento = buscarPorId(id);
        agendamento.setStatus(StatusAgendamento.CANCELADO);
        return agendamentoRepository.save(agendamento);
    }
}
