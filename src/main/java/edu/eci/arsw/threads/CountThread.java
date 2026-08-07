/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.threads;

/**
 *
 * @author hcadavid
 */
public class CountThread extends Thread {

    private final int limiteInferior;
    private final int limiteSuperior;

    public CountThread(String nombre, int limiteInferior, int limiteSuperior) {
        super(nombre);
        this.limiteInferior = limiteInferior;
        this.limiteSuperior = limiteSuperior;
    }

    @Override
    public void run() {
        for (int numero = limiteInferior; numero <= limiteSuperior; numero++) {
            System.out.println(getName() + " -> " + numero);
        }
    }
}
