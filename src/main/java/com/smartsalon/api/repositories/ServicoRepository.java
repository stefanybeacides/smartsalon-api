package com.smartsalon.api.repositories;

import com.smartsalon.api.entities.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository <Servico, Long> {
}
