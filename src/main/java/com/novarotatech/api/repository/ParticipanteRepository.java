package com.novarotatech.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.novarotatech.api.model.Participante;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
}