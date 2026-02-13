package com.examen.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.empresa.model.Trabajo;

public interface ITrabajoRepository extends JpaRepository<Trabajo, Long>{

}
