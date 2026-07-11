/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.controller;

import guilda.model.Cacador;
import guilda.service.CacadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author tomas
 */

@RestController
@RequestMapping("/cacadores")
public class CacadorController {


    @Autowired
    private CacadorService service;


    @GetMapping
    public List<Cacador> listar() {
        return service.listarTodos();
    }


    @PostMapping
    public Cacador criar(@RequestBody Cacador cacador) {
        return service.salvar(cacador);
    }


    @GetMapping("/{id}")
    public Cacador buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }


    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
    
    @PutMapping("/{id}")
    public Cacador atualizar(
            @PathVariable Long id,
            @RequestBody Cacador cacador) {

        return service.atualizar(id, cacador);
    }
}