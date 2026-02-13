package com.examen.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.empresa.model.Persona;

public interface IPersonaRepository extends JpaRepository<Persona, Long>{

}
