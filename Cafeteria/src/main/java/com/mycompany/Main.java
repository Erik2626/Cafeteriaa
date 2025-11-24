/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany;

import com.mycompany.Command.CafeCommand;
import com.mycompany.Command.Command;
import com.mycompany.Command.JugoCommand;
import com.mycompany.Command.TostadaCommand;
import com.mycompany.cafeteria.Cafetera;
import com.mycompany.cafeteria.Exprimidor;
import com.mycompany.cafeteria.Mesero;
import com.mycompany.cafeteria.Tostadora;

/**
 *
 * @author nikol y erik
 */
public class Main {
    public static void main(String[] args) {

        Mesero mesero = new Mesero();

      
        Cafetera cafetera = new Cafetera();
        Tostadora tostadora = new Tostadora();
        Exprimidor exprimidor = new Exprimidor();

       
        Command pedidoCafe = new CafeCommand(cafetera);
        Command pedidoTostada = new TostadaCommand(tostadora);
        Command pedidoJugo = new JugoCommand(exprimidor);

     
        mesero.tomarPedido(pedidoCafe);

       
        mesero.cambiarPedido(pedidoJugo);

        
        mesero.enviarACocina();

       
        mesero.cancelarPedido();
    }
}