package com.examen.empresa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examen.empresa.model.Trabajo;
import com.examen.empresa.service.implementations.TrabajoService;

public class TrabajoController {

@RestController
@RequestMapping("/api/trabajo")
public class TrabajoRestController {

    @Autowired
    public TrabajoService trabajoService;

    @GetMapping
    public List<Trabajo> findAll(){
        return trabajoService.findAll();
    }

    @GetMapping("/{id}")
    public Trabajo findById(@PathVariable("id") Long id){
        return trabajoService.findTrabajoById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTrabajo(@PathVariable("id") Long id){
        trabajoService.deleteTrabajoById(id);
    }

    @PostMapping("/actualizar/{id}")
    public Trabajo updateTrabajo(Long id, Trabajo Trabajo){
        return trabajoService.updateTrabajoById(id, Trabajo);
    }

    @PostMapping("/add")
    public Trabajo addTrabajo(Trabajo Trabajo){
        return trabajoService.addTrabajo(Trabajo);
    }
}

}
