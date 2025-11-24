/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Command;

import com.mycompany.cafeteria.Tostadora;

/**
 *
 * @author nikol y erik
 */
public class TostadaCommand implements Command {
    private Tostadora tostadora;

    public TostadaCommand(Tostadora tostadora) {
        this.tostadora = tostadora;
    }

    @Override
    public void execute() {
        tostadora.prepararTostada();
    }

    @Override
    public void undo() {
        tostadora.cancelarTostada();
    }
}