/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uniminuto.taller.service;

import org.springframework.stereotype.Service;

@Service
public class MailSender {
     public void send(String correo, String mensaje) {

        System.out.println("Correo enviado");
    }
}
