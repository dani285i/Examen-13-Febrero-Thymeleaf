package com.examen.empresa.web;

import org.springframework.stereotype.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/controller/trabajo")
public class TrabajoController {

    @Autowired
    private TrabajoService trabajoService;
    
    @GetMapping
    public String findAll(Model model){
        model.addAttribute("trabajo", trabajoService.findAllTrabajo());
        return "trabajo/index";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable("id") Long id, Model model){
        model.addAttribute("trabajo", trabajoService.findById(id));
        return "trabajo/index";
    }

}
