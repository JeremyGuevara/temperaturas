/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temperaturas;

/**
 *
 * @author PC
 */
public class Temperaturas {

    public static void main(String[] args) {
        
       
        
        // Definir días de la semana
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int numDias = dias.length;
        int horas = 24; // 24 horas para las temperaturas
        double[][] temperaturas = new double[numDias][horas];
        
        // Ingreso de temperaturas
        for (int i = 0; i < numDias; i++) {
            System.out.println("Ingrese las temperaturas para " + dias[i] + ":");
            for (int j = 0; j < horas; j++) {
                System.out.print("Hora " + j + ": ");
               
            }
        }
        
        // Sumar y calcular promedios
        double[] promedios = new double[numDias];
        
        for (int i = 0; i < numDias; i++) {
            double suma = 0;
            for (int j = 0; j < horas; j++) {
                suma += temperaturas[i][j];
            }
            promedios[i] = suma / horas; // Calcular promedio para el día
        }
        
        // Mostrar promedios por día
        System.out.println("\nPromedio de temperaturas por día:");
        for (int i = 0; i < numDias; i++) {
            System.out.printf("%s: %.2f°C\n", dias[i], promedios[i]);
        }
        
       
    }
}

