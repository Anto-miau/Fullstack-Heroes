package com.example.heroes.heroes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.heroes.heroes.model.Heroe;
import com.example.heroes.heroes.service.HeroeService;

@RestController
@RequestMapping("/api/v1/heroes")
public class HeroeController {

    @Autowired
    private HeroeService heroeService;

    @GetMapping
    public List<Heroe> todosLosHeroes(){
       return heroeService.getHeroes();
    }

    @GetMapping("{id}")
    public Heroe buscarPorId(@PathVariable Integer id){
       return heroeService.getHeroeById(id);
    }

    @PostMapping
    public Heroe agregarHeroe(@RequestBody Heroe hero){
       return heroeService.saveHeroe(hero);
    }

    @PutMapping
    public Heroe editarHeroe(@RequestBody Heroe hero){
       return heroeService.updateHeroe(hero);
    }

    @DeleteMapping("{id}")
    public String eliminarHeroe(@PathVariable Integer id){
       return heroeService.deleteHeroe(id);
    }


}
