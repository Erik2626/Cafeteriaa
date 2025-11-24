/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cafeteria;

import com.mycompany.Command.Command;

/**
 *
 * @author nikol y erik
 */
public class Mesero {
    private Command pedidoActual;

    public void tomarPedido(Command command) {
        pedidoActual = command;
        System.out.println("Pedido tomado. Aún sin enviar a cocina.");
    }

    public void enviarACocina() {
        if (pedidoActual != null) {
            pedidoActual.execute();
        }
    }

    public void cancelarPedido() {
        if (pedidoActual != null) {
            pedidoActual.undo();
            System.out.println("Pedido cancelado antes de preparar.");
        }
    }

    public void cambiarPedido(Command nuevoPedido) {
        System.out.println("Modificando pedido...");
        pedidoActual = nuevoPedido;
    }
}
