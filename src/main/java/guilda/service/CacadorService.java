/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.service;

import guilda.exception.ResourceNotFoundException;
import guilda.model.Cacador;
import guilda.repository.CacadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *
 * @author tomas
 */
@Service
public class CacadorService {

    @Autowired
    private CacadorRepository repository;


    public List<Cacador> listarTodos() {
        return repository.findAll();
    }


    public Cacador buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Caçador não encontrado com ID: " + id
                        )
                );
    }


    public Cacador salvar(Cacador cacador) {

        if (cacador.getNome() == null || cacador.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do caçador é obrigatório"
            );
        }

        if (cacador.getClasse() == null || cacador.getClasse().isBlank()) {
            throw new IllegalArgumentException(
                    "A classe do caçador é obrigatória"
            );
        }

        if (cacador.getNivel() <= 0) {
            throw new IllegalArgumentException(
                    "O nível deve ser maior que zero"
            );
        }

        return repository.save(cacador);
    }


    public Cacador atualizar(Long id, Cacador novoCacador) {

        return repository.findById(id)
                .map(cacador -> {

                    cacador.setNome(novoCacador.getNome());
                    cacador.setClasse(novoCacador.getClasse());
                    cacador.setNivel(novoCacador.getNivel());
                    cacador.setCidadeOrigem(novoCacador.getCidadeOrigem());

                    return repository.save(cacador);

                })
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Caçador não encontrado com ID: " + id
                        )
                );
    }


    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Caçador não encontrado com ID: " + id
            );
        }

        repository.deleteById(id);
    }
}

