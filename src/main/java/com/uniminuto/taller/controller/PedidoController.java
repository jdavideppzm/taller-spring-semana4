/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.controller;

import com.uniminuto.taller.model.Pedido;
import com.uniminuto.taller.service.NotificationService;
import com.uniminuto.taller.service.PedidoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;
    private final NotificationService notif;

    public PedidoController(
            PedidoService service,
            NotificationService notif) {

        this.service = service;
        this.notif = notif;
    }

 @PostMapping
public String crear(@RequestBody Pedido p) {

    service.validar(p);

    service.guardar(p);

    notif.enviar(p);

    return "Pedido procesado correctamente";
} 

@GetMapping
public String prueba() {

    return "API funcionando correctamente";
}
    
}