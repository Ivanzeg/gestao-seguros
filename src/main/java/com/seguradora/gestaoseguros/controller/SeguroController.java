package com.seguradora.gestaoseguros.controller;


import com.seguradora.gestaoseguros.model.Seguro;
import com.seguradora.gestaoseguros.service.SeguroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/seguros")
public class SeguroController {

    @Autowired
    private SeguroService seguroService;

    //cria venda (created)
    @PostMapping
    public ResponseEntity<Seguro> criarSeguro(@RequestBody Seguro seguro) {
        Seguro novoSeguro = seguroService.salvar(seguro);
        return ResponseEntity.ok(novoSeguro);
    }

    //lista todos (get)
    @GetMapping
    public List<Seguro> listarTodos() {
        return seguroService.listarTodos();
    }

    // lista por id (get)
    @GetMapping("/{id}")
    public ResponseEntity<Seguro> buscarPorId(@PathVariable Long id) {
        return seguroService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // lista por numedo de apolice (get)
    @GetMapping("/numero-apolice/{numeroApolice}")
    public List<Seguro> buscarPorNumeroApolice(@PathVariable String numeroApolice) {
        return seguroService.buscarPorNumeroApolice(numeroApolice);
    }

    // cancela (put)
    @PutMapping("/cancelar/{id}")
    public ResponseEntity<Seguro> cancelarSeguro(@PathVariable Long id) {
        return seguroService.cancelarSeguro(id)
                .map(ResponseEntity::ok) // Se cancelar com sucesso, retorna 200 OK
                .orElse(ResponseEntity.badRequest().build()); // Se não encontrar (404) ou não puder cancelar (Regra de Negócio), retorna 400 Bad Request
    }


    // remove (delete)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        seguroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // conta os seguros vendidos (get)
    @GetMapping("/contagem")
    public long contarSeguros() {
        return seguroService.contarSeguros();
    }

}
