package com.examen.empresa.service.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examen.empresa.model.Trabajo;
import com.examen.empresa.model.Trabajo;
import com.examen.empresa.repository.ITrabajoRepository;
import com.examen.empresa.service.interfaces.ITrabajoService;

@Service
public class TrabajoService implements ITrabajoService{

    @Autowired
    private ITrabajoRepository trabajoRepo;

    @Override
    public List<Trabajo> findAll() {
        return trabajoRepo.findAll();
    }

    @Override
    public Trabajo findTrabajoById(Long id) {
        return trabajoRepo.findById(id).orElse(null);
    }

    @Override
    public void deleteTrabajoById(Long id) {
        trabajoRepo.deleteById(id);
    }

    @Override
    public Trabajo updateTrabajoById(Long id, Trabajo trabajo) {
        if (trabajoRepo.existsById(id)) {
            return updateTrabajoById(id, trabajo);
        }
        return null;
    }

    @Override
    public Trabajo addTrabajo(Trabajo trabajo) {
        return addTrabajo(trabajo);
    }

}
