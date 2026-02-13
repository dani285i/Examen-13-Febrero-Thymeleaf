package com.examen.empresa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examen.empresa.model.Persona;
import com.examen.empresa.service.implementations.PersonaService;

@RestController
@RequestMapping("/api/persona")
public class PersonaRestController {

    @Autowired
    public PersonaService personaService;

    @GetMapping
    public List<Persona> findAll(){
        return personaService.findAll();
    }

    @GetMapping("/{id}")
    public Persona findById(@PathVariable("id") Long id){
        return personaService.findPersonaById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deletePersona(@PathVariable("id") Long id){
        personaService.deletePersonaById(id);
    }

    @PostMapping("/actualizar/{id}")
    public Persona updatePersona(Long id, Persona persona){
        return personaService.updatePersonaById(id, persona);
    }

    @PostMapping("/add")
    public Persona addPersona(Persona persona){
        return personaService.addPersona(persona);
    }

}


