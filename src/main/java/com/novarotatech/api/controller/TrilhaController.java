package com.novarotatech.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.novarotatech.api.model.Trilha;
import com.novarotatech.api.repository.TrilhaRepository;

@RestController
@RequestMapping("/trilhas")
@CrossOrigin(origins = "*")
public class TrilhaController {

    @Autowired
    private TrilhaRepository trilhaRepository;

    @GetMapping
    public List<Trilha> listarTodas() {
        return trilhaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trilha> buscarPorId(@PathVariable Long id) {
        return trilhaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Trilha criar(@RequestBody Trilha trilha) {
        return trilhaRepository.save(trilha);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trilha> atualizar(@PathVariable Long id, @RequestBody Trilha dadosAtualizados) {
        return trilhaRepository.findById(id)
                .map(trilha -> {
                    dadosAtualizados.setId(id);
                    return ResponseEntity.ok(trilhaRepository.save(dadosAtualizados));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!trilhaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        trilhaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}