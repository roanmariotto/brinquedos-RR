package com.AC04.poo.brinquedos_RR.controller;

import com.AC04.poo.brinquedos_RR.model.Brinquedo;
import com.AC04.poo.brinquedos_RR.repository.BrinquedoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/brinquedos")
public class BrinquedoController {

    @Autowired
    private BrinquedoRepository repository;

    @PostMapping
    public ResponseEntity<Brinquedo> criar(@Valid @RequestBody Brinquedo brinquedo) {
        Brinquedo salvo = repository.save(brinquedo);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Brinquedo>> listarTodos() {
        List<Brinquedo> lista = repository.findAll();
        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Brinquedo> buscarPorId(@PathVariable Long id) {
        Optional<Brinquedo> brinquedo = repository.findById(id);
        return brinquedo.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Brinquedo> atualizar(@PathVariable Long id, @Valid @RequestBody Brinquedo brinquedoAtualizado) {
        Optional<Brinquedo> existente = repository.findById(id);
        if (existente.isPresent()) {
            Brinquedo brinquedo = existente.get();
            brinquedo.setNome(brinquedoAtualizado.getNome());
            brinquedo.setTipo(brinquedoAtualizado.getTipo());
            brinquedo.setClassificacao(brinquedoAtualizado.getClassificacao());
            brinquedo.setTamanho(brinquedoAtualizado.getTamanho());
            brinquedo.setPreco(brinquedoAtualizado.getPreco());
            brinquedo.setDescricao(brinquedoAtualizado.getDescricao());
            brinquedo.setMarca(brinquedoAtualizado.getMarca());
            Brinquedo salvo = repository.save(brinquedo);
            return ResponseEntity.ok(salvo);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}