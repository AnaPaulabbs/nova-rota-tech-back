package com.novarotatech.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.novarotatech.api.model.Inscricao;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
}