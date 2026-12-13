package com.novarotatech.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.novarotatech.api.model.Inscricao;
import com.novarotatech.api.repository.InscricaoRepository;

@RestController 
@RequestMapping("/inscricoes")
@CrossOrigin(origins = "*")
public class InscricaoController {

    @Autowired
    private InscricaoRepository inscricaoRepository;

    @GetMapping
    public List<Inscricao> listarTodas() {
        return inscricaoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscricao> buscarPorId(@PathVariable Long id) {
        return inscricaoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Inscricao criar(@RequestBody Inscricao inscricao) {
        return inscricaoRepository.save(inscricao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inscricao> atualizar(@PathVariable Long id, @RequestBody Inscricao dadosAtualizados) {
        return inscricaoRepository.findById(id)
                .map(inscricao -> {
                    dadosAtualizados.setId(id);
                    return ResponseEntity.ok(inscricaoRepository.save(dadosAtualizados));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!inscricaoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        inscricaoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}