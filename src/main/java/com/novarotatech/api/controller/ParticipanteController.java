package com.novarotatech.api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.novarotatech.api.model.Participante;
import com.novarotatech.api.repository.ParticipanteRepository;

@RestController
@RequestMapping("/participantes")
@CrossOrigin(origins = "*")
public class ParticipanteController {

    @Autowired
    private ParticipanteRepository participanteRepository;

    @GetMapping
    public List<Participante> listarTodos() {
        return participanteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscarPorId(@PathVariable Long id) {
        return participanteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Participante criar(@RequestBody Participante participante) {
        return participanteRepository.save(participante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Participante> atualizar(@PathVariable Long id, @RequestBody Participante dadosAtualizados) {
        return participanteRepository.findById(id)
                .map(participante -> {
                    dadosAtualizados.setId(id);
                    return ResponseEntity.ok(participanteRepository.save(dadosAtualizados));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!participanteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        participanteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}