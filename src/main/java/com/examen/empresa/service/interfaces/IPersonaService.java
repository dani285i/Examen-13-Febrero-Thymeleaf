package com.examen.empresa.service.interfaces;

import java.util.List;

import com.examen.empresa.model.Persona;

public interface IPersonaService {

    public List<Persona> findAll();

    public Persona findPersonaById(Long id);

    public void deletePersonaById(Long id);

    public Persona updatePersonaById(Long id, Persona persona);

    public Persona addPersona(Persona persona);

}
