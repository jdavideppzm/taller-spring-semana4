/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.service;

import com.uniminuto.taller.model.Pedido;
import com.uniminuto.taller.repository.PedidoRepoJpa;
import org.springframework.stereotype.Service;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepoJpa repo;
    private final CalculadoraImpuestos calc;
    private final InventarioService inventario;
    private final MailSender mail;

    public PedidoServiceImpl(
            PedidoRepoJpa repo,
            CalculadoraImpuestos calc,
            InventarioService inventario,
            MailSender mail) {

        this.repo = repo;
        this.calc = calc;
        this.inventario = inventario;
        this.mail = mail;
    }

    @Override
    public void validar(Pedido p) {

        if (calc.calcular(p) > 1000000) {

            throw new RuntimeException("Impuestos demasiado altos");
        }
    }

    @Override
    public void guardar(Pedido p) {

        repo.save(p);

        inventario.descontar(p);

        mail.send("admin@empresa.com", "Nuevo pedido");
    }
}