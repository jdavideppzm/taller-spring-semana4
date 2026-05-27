/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.service;

import com.uniminuto.taller.model.Pedido;
import org.springframework.stereotype.Service;

@Service
public class InventarioService {
    public void descontar(Pedido p) {

        System.out.println("Inventario descontado");
    }
}
