package com.smartsalon.api.services;

import com.smartsalon.api.entities.Servico;
import com.smartsalon.api.repositories.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;

    public Servico salvar(Servico servico) {
        return servicoRepository.save(servico);
    }

    public Servico buscarPorId(Long id) {
        return servicoRepository.findById(id).orElse(null);
    }

    public List<Servico> listarTodos() {
        return servicoRepository.findAll();
    }

    public Servico atualizar(Long id, Servico servicoAtualizado) {
        Servico servico = buscarPorId(id);

        if (servico == null) {
            return null;
        }

        servico.setNomeServico(servicoAtualizado.getNomeServico());
        servico.setValor(servicoAtualizado.getValor());
        servico.setDuracao(servicoAtualizado.getDuracao());

        return servicoRepository.save(servico);
    }

    public void deletar(Long id) {
        servicoRepository.deleteById(id);
    }
}
