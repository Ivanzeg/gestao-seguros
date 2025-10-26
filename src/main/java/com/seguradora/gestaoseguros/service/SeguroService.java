package com.seguradora.gestaoseguros.service;

import com.seguradora.gestaoseguros.model.Seguro;
import com.seguradora.gestaoseguros.repository.SeguroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class SeguroService {
    @Autowired
    private SeguroRepository seguroRepository;

    //venda
    public Seguro salvar(Seguro seguro) {
        if (seguro.getStatus() == null || seguro.getStatus().isEmpty()) {
            seguro.setStatus("Vigente");
        }
        return seguroRepository.save(seguro);
    }

    //listar todos
    public List<Seguro> listarTodos() {
        return seguroRepository.findAll();
    }

    // listar por id
    public Optional<Seguro> buscarPorId(Long id) {
        return seguroRepository.findById(id);
    }

    //listar por numero de apolice
    public List<Seguro> buscarPorNumeroApolice(String numeroApolice) {
        return seguroRepository.findByNumeroApolice(numeroApolice);
    }

    // alterar status
    public Optional<Seguro> cancelarSeguro(Long id) {
        Optional<Seguro> seguroOptional = seguroRepository.findById(id);

        if (seguroOptional.isPresent()) {
            Seguro seguro = seguroOptional.get();
            // Lógica de Cancelamento
            if ("Vigente".equalsIgnoreCase(seguro.getStatus())) {
                seguro.setStatus("Cancelado");
                return Optional.of(seguroRepository.save(seguro));
            }
        }
        return Optional.empty();
    }

    // deletar ou remover
    public void deletar(Long id) {
        seguroRepository.deleteById(id);
    }

    // contar
    public long contarSeguros() {
        return seguroRepository.count();
    }


}
