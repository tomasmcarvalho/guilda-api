/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package guilda.repository;

import guilda.model.Cacador;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author tomas
 */
public interface CacadorRepository extends JpaRepository<Cacador, Long> {

}