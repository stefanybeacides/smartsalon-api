package com.smartsalon.api.repositories;

import com.smartsalon.api.entities.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {

    Optional<Clientes> findByEmail(String email);
}
