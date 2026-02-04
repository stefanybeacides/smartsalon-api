package com.smartsalon.api.services;

import com.smartsalon.api.entities.Servico;
import com.smartsalon.api.exceptions.RecursoNaoEncontradoException;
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
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço", id));
    }

    public List<Servico> listarTodos() {
        return servicoRepository.findAll();
    }

    public Servico atualizar(Long id, Servico servicoAtualizado) {
        Servico servico = buscarPorId(id);
        servico.setNomeServico(servicoAtualizado.getNomeServico());
        servico.setValor(servicoAtualizado.getValor());
        servico.setDuracao(servicoAtualizado.getDuracao());
        return servicoRepository.save(servico);
    }

    public void deletar(Long id) {
        if (!servicoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Serviço", id);
        }
        servicoRepository.deleteById(id);
    }
}
