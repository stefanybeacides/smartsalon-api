package com.smartsalon.api.repositories;

import com.smartsalon.api.entities.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository <Agendamento, Long> {

    boolean existsByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);

}
