/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.repository;

import com.uniminuto.taller.model.Pedido;
import org.springframework.stereotype.Repository;

@Repository
public class PedidoRepoJpa {
    public void save(Pedido p) {

        System.out.println("Pedido guardado en BD");
    }
}
