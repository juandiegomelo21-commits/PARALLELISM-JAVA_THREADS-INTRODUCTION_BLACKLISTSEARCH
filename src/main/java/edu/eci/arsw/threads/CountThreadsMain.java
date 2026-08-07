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
public class CountThreadsMain {
    
    private static final int[][] RANGOS_JUAN = {
        {0, 99},
        {99, 199},
        {200, 299}
    };

    public static void main(String args[]){

        CountThread[] hilosDeJuan = new CountThread[RANGOS_JUAN.length];

        for (int i = 0; i < RANGOS_JUAN.length; i++) {
            hilosDeJuan[i] = new CountThread("Hilo-Juan-" + (i + 1), RANGOS_JUAN[i][0], RANGOS_JUAN[i][1]);
        }

        for (CountThread hilo : hilosDeJuan) {
            hilo.start();
        }
    }
    
}
