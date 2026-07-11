/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.controller;

import guilda.model.Missao;
import org.springframework.beans.factory.annotation.Autowired;
import guilda.service.MissaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author tomas
 */
@RestController
@RequestMapping("/missoes")
@CrossOrigin(origins = "*")
public class MissaoController {

    @Autowired
    private MissaoService service;


    // GET - listar todas as missões
    @GetMapping
    public List<Missao> listarTodas() {
        return service.listarTodas();
    }


    // GET - buscar missão por ID
    @GetMapping("/{id}")
    public ResponseEntity<Missao> buscarPorId(@PathVariable Long id) {

        Missao missao = service.buscarPorId(id);

        if (missao == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(missao);
    }


    // POST - criar missão
    @PostMapping
    public Missao criar(@RequestBody Missao missao) {
        return service.salvar(missao);
    }

    // PUT - atualizar missão
    @PutMapping("/{id}")
    public ResponseEntity<Missao> atualizar(
            @PathVariable Long id,
            @RequestBody Missao missao) {

        Missao atualizada = service.atualizar(id, missao);

        if (atualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(atualizada);
    }


    // DELETE - remover missão
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }
}