package com.examen.empresa.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.examen.empresa.service.implementations.PersonaService;

import ch.qos.logback.core.model.Model;

@Controller
@RequestMapping("/controller/persona")
public class PersonaController {

    @Autowired
    private PersonaService personaService;
    
    @GetMapping
    public String findAll(Model model){
        model.addAttribute("persona", personaService.findAll());
        return "persona/index";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable("id") Long id, Model model){
        model.addAttribute("persona", personaService.findById(id));
        return "persona/index";
    }

}
