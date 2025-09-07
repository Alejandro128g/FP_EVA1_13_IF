/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_13_if;

import java.util.Scanner;

/**
 *
 * @author ALEJANDRO JAQUEZ
 */
public class EVA1_13_IF {

    public static void main(String[] args) {
   
        //Declaración de variables
        Scanner input = new Scanner(System.in);
        double calif;

        //Captura
        System.out.println("Escribe tu calificación: ");
        calif = input.nextDouble();

        //Estructura de control If - Then - Else
        //If solo evalua Verdadero (true) o Falso (false)
        if(calif >= 70){
            //Aqui va lo que corresponde a verdadero
            System.out.println("Felicidades, acreditaste!!!");
        }else{
            System.out.println("AZOTES!!!");
        }
    }
}
