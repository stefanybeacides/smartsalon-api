package com.smartsalon.api.services;

import com.smartsalon.api.entities.Clientes;
import com.smartsalon.api.exceptions.RecursoNaoEncontradoException;
import com.smartsalon.api.repositories.ClientesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientesService {

    private final ClientesRepository clientesRepository;

    public Clientes salvar(Clientes cliente) {
        return clientesRepository.save(cliente);
    }

    public Clientes buscarPorId(Long id) {
        return clientesRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente", id));
    }

    public Clientes buscarPorEmail(String email) {
        return clientesRepository.findByEmail(email).orElse(null);
    }

    public List<Clientes> listarTodos() {
        return clientesRepository.findAll();
    }

    public Clientes atualizar(Long id, Clientes clienteAtualizado) {
        Clientes cliente = buscarPorId(id);
        cliente.setNome(clienteAtualizado.getNome());
        cliente.setEmail(clienteAtualizado.getEmail());
        cliente.setTelefone(clienteAtualizado.getTelefone());
        return clientesRepository.save(cliente);
    }

    public void deletar(Long id) {
        if (!clientesRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Cliente", id);
        }
        clientesRepository.deleteById(id);
    }
}
