/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Command;

import com.mycompany.cafeteria.Cafetera;

/**
 *
 * @author nikol y erik
 */
public class CafeCommand implements Command {
    private Cafetera cafetera;

    public CafeCommand(Cafetera cafetera) {
        this.cafetera = cafetera;
    }

    @Override
    public void execute() {
        cafetera.prepararCafe();
    }

    @Override
    public void undo() {
        cafetera.cancelarCafe();
    }
}