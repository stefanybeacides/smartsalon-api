package com.smartsalon.api.dtos;

import com.smartsalon.api.entities.enums.StatusAgendamento;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AgendamentoDTO {
    private Long id;
    private LocalDateTime dataHora;
    private StatusAgendamento status;
    private Long clienteId;
    private Long servicoId;
    private String nomeCliente;
    private String nomeServico;
}
