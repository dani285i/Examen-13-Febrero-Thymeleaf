package com.examen.empresa.service.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examen.empresa.model.Persona;
import com.examen.empresa.repository.IPersonaRepository;
import com.examen.empresa.service.interfaces.IPersonaService;

@Service
public class PersonaService implements IPersonaService {

    @Autowired
    private IPersonaRepository personaRepo;

    @Override
    public List<Persona> findAll() {
        return personaRepo.findAll();
    }

    @Override
    public Persona findPersonaById(Long id) {
        return personaRepo.findById(id).orElse(null);
    }

    @Override
    public void deletePersonaById(Long id) {
        personaRepo.deleteById(id);
    }

    @Override
    public Persona updatePersonaById(Long id, Persona persona) {
        if (personaRepo.existsById(id)) {
            return updatePersonaById(id, persona);
        }
        return null;
    }

    @Override
    public Persona addPersona(Persona persona) {
        return addPersona(persona);
    }

}
