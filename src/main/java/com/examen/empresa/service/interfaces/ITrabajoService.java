package com.examen.empresa.service.interfaces;

import java.util.List;

import com.examen.empresa.model.Trabajo;

public interface ITrabajoService {

    public List<Trabajo> findAll();

    public Trabajo findTrabajoById(Long id);

    public void deleteTrabajoById(Long id);

    public Trabajo updateTrabajoById(Long id, Trabajo trabajo);

    public Trabajo addTrabajo(Trabajo trabajo);

}
