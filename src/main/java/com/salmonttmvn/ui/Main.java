package com.salmonttmvn.ui;

import com.salmonttmvn.data.GestorDatos;

/**
 * Punto de entrada del programa.
 * Inicializa GestorDatos e imprime información de la producción y las decisiones de comercio.
 */
public class Main {
    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        System.out.println("");
        gestor.cargarExcel("produccion.xlsx");
        System.out.println("");

        System.out.println("===================== Produccion de Salmones 2025 =====================");
        gestor.mostrarSalmones();

        System.out.println("");
        System.out.println("--------------- Decisiones de Comercio ---------------");
        gestor.ventaSalmones();

    }
}