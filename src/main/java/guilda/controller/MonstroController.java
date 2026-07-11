/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.controller;

import guilda.model.Monstro;
import guilda.service.MonstroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 *
 * @author tomas
 */

@RestController
@RequestMapping("/monstros")
@CrossOrigin(origins = "*")
public class MonstroController {

    @Autowired
    private MonstroService service;


    @GetMapping
    public List<Monstro> listarTodos(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String dificuldade) {

        return service.filtrar(tipo, dificuldade);
    }


    @GetMapping("/{id}")
    public Monstro buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }


    @PostMapping
    public Monstro salvar(@RequestBody Monstro monstro) {
        return service.salvar(monstro);
    }


    @PutMapping("/{id}")
    public Monstro atualizar(
            @PathVariable Long id,
            @RequestBody Monstro monstro) {

        return service.atualizar(id, monstro);
    }
    
    @GetMapping("/pagina")
        public Page<Monstro> listarPaginado(
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "10") int size) {


            Pageable pageable = PageRequest.of(page, size);

            return service.listarPaginado(pageable);
        }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}