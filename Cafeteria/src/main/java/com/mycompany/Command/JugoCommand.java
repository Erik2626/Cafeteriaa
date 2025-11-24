/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Command;

import com.mycompany.cafeteria.Exprimidor;

/**
 *
 * @author nikol y erik
 */
public class JugoCommand implements Command {
    private Exprimidor exprimidor;

    public JugoCommand(Exprimidor exprimidor) {
        this.exprimidor = exprimidor;
    }

    @Override
    public void execute() {
        exprimidor.prepararJugo();
    }

    @Override
    public void undo() {
        exprimidor.cancelarJugo();
    }
}