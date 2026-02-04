package com.smartsalon.api.config;

import com.smartsalon.api.entities.Servico;
import com.smartsalon.api.repositories.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ServicoDataLoader implements CommandLineRunner {

    private final ServicoRepository servicoRepository;

    @Override
    public void run(String... args) {
        if (servicoRepository.count() > 0) {
            return;
        }
        List<Servico> servicos = List.of(
                servico("CORTE", 45, "Corte de cabelo masculino ou feminino", new BigDecimal("80.00")),
                servico("ESCOVA", 30, "Escova para finalização do cabelo", new BigDecimal("40.00")),
                servico("TINTURA", 120, "Coloração completa do cabelo", new BigDecimal("150.00")),
                servico("PROGRESSIVA", 180, "Tratamento progressiva para alisamento", new BigDecimal("250.00")),
                servico("PERMANENTE", 120, "Permanente para ondulação do cabelo", new BigDecimal("120.00")),
                servico("PENTEADO", 60, "Penteado para eventos e ocasiões especiais", new BigDecimal("90.00")),
                servico("MAQUIAGEM", 60, "Maquiagem completa para dia ou noite", new BigDecimal("100.00")),
                servico("MANICURE", 45, "Cuidados com as unhas das mãos", new BigDecimal("35.00")),
                servico("PEDICURE", 60, "Cuidados com as unhas dos pés", new BigDecimal("45.00"))
        );
        servicoRepository.saveAll(servicos);
    }

    private static Servico servico(String nome, int duracaoMin, String descricao, BigDecimal valor) {
        Servico s = new Servico();
        s.setNomeServico(nome);
        s.setDuracao(duracaoMin);
        s.setDescricao(descricao);
        s.setValor(valor);
        return s;
    }
}
