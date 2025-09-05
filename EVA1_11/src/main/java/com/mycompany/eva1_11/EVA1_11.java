/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_11;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_11 {

    public static void main(String[] args) {
        //CALCULO DE VELOCIDAD:
        //SOLICITAR DISTANCIA (M) Y TIEMPO (S)
        //CALCULAR LA VELOCIDAD (M/S)
        //DECLARAR VARIABLES Y SCANNER
        Scanner input = new Scanner(System.in);
        double distancia, velocidad, tiempo, velocidadkmH;
        System.out.println("Captura la distancia (en metros):");
        distancia = input.nextDouble();
        System.out.println("Captura el tiempo (en segundos):");
        tiempo = input.nextDouble();
        velocidad = distancia / tiempo;
        System.out.println("La velocidad (m/s) es:");
        System.out.println(velocidad);
        velocidadkmH = velocidad * 3.6;
        System.out.println("La velocidad es km/hr es:");
         System.out.println(velocidadkmH);
        
        
       
        
    }
}
