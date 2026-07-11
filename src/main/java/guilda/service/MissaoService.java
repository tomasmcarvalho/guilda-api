/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guilda.service;

import guilda.model.Missao;
import guilda.repository.MissaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import guilda.exception.ResourceNotFoundException;

import java.util.List;

/**
 *
 * @author tomas
 */
@Service
public class MissaoService {

    @Autowired
    private MissaoRepository repository;


    // Listar todas as missões
    public List<Missao> listarTodas() {
        return repository.findAll();
    }


    // Buscar missão por ID
    public Missao buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Missão não encontrada com ID: " + id
                    )
                );
    }


    // Salvar missão
    public Missao salvar(Missao missao) {

        if (missao.getNome() == null || missao.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da missão é obrigatório"
            );
        }

        if (missao.getStatus() == null || missao.getStatus().isBlank()) {
            throw new IllegalArgumentException(
                    "O status da missão é obrigatório"
            );
        }

        if (missao.getCacador() == null) {
            throw new IllegalArgumentException(
                    "A missão precisa de um caçador responsável"
            );
        }

        if (missao.getMonstro() == null) {
            throw new IllegalArgumentException(
                    "A missão precisa de um monstro alvo"
            );
        }

        return repository.save(missao);
    }

    // Atualizar missão
    public Missao atualizar(Long id, Missao novaMissao) {

        return repository.findById(id)
                .map(missao -> {

                    missao.setNome(novaMissao.getNome());
                    missao.setStatus(novaMissao.getStatus());
                    missao.setCacador(novaMissao.getCacador());
                    missao.setMonstro(novaMissao.getMonstro());

                    return repository.save(missao);

                }).orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Missão não encontrada com ID: " + id
                    )
            );
    }


    // Deletar missão
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}