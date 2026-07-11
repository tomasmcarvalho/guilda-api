/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package guilda.repository;

import guilda.model.Monstro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 *
 * @author tomas
 */

public interface MonstroRepository extends JpaRepository<Monstro, Long> {

    List<Monstro> findByTipo(String tipo);

    List<Monstro> findByDificuldade(String dificuldade);

    List<Monstro> findByTipoAndDificuldade(String tipo, String dificuldade);

    Page<Monstro> findAll(Pageable pageable);
}