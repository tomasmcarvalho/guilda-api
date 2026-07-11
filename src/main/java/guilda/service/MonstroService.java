/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.service;

import guilda.exception.ResourceNotFoundException;
import guilda.model.Monstro;
import guilda.repository.MonstroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 *
 * @author tomas
 */
@Service
public class MonstroService {

    @Autowired
    private MonstroRepository repository;


    public List<Monstro> listarTodos() {
        return repository.findAll();
    }
    
    public Page<Monstro> listarPaginado(Pageable pageable) {

        return repository.findAll(pageable);

    }
    
    public List<Monstro> filtrar(String tipo, String dificuldade) {

        if (tipo != null && dificuldade != null) {
            return repository.findByTipoAndDificuldade(tipo, dificuldade);
        }

        if (tipo != null) {
            return repository.findByTipo(tipo);
        }

        if (dificuldade != null) {
            return repository.findByDificuldade(dificuldade);
        }

        return repository.findAll();
    }

    public Monstro buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Monstro não encontrado com ID: " + id
                        )
                );
    }


    public Monstro salvar(Monstro monstro) {

        if (monstro.getNome() == null || monstro.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do monstro é obrigatório"
            );
        }


        if (monstro.getTipo() == null || monstro.getTipo().isBlank()) {
            throw new IllegalArgumentException(
                    "O tipo do monstro é obrigatório"
            );
        }


        if (monstro.getDificuldade() == null 
                || monstro.getDificuldade().isBlank()) {

            throw new IllegalArgumentException(
                    "A dificuldade do monstro é obrigatória"
            );
        }


        if (monstro.getRecompensaOuro() < 0) {
            throw new IllegalArgumentException(
                    "A recompensa não pode ser negativa"
            );
        }


        return repository.save(monstro);
    }


    public Monstro atualizar(Long id, Monstro novoMonstro) {

        return repository.findById(id)
                .map(monstro -> {

                    monstro.setNome(novoMonstro.getNome());
                    monstro.setTipo(novoMonstro.getTipo());
                    monstro.setDificuldade(novoMonstro.getDificuldade());
                    monstro.setRecompensaOuro(
                            novoMonstro.getRecompensaOuro()
                    );

                    return repository.save(monstro);

                })
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Monstro não encontrado com ID: " + id
                        )
                );
    }


    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Monstro não encontrado com ID: " + id
            );
        }

        repository.deleteById(id);
    }
}