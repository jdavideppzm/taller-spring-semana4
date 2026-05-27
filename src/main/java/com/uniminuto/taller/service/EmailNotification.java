/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.service;

import com.uniminuto.taller.model.Pedido;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotification implements NotificationService {
     
    @Override
    public void enviar(Pedido p) {

        System.out.println("Notificación enviada por EMAIL");
    }
}
