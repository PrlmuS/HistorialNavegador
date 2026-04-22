/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.navegador;

import java.util.Stack;

/**
 *
 * @author ALEYS
 */


public class HistorialNavegador {

    private final Stack<String> atras = new Stack<>();
    private final Stack<String> adelante = new Stack<>();
    private String actual = "";

    public void visitar(String url) {
        if (!actual.equals("")) {
            atras.push(actual);
        }
        actual = url;
        adelante.clear();
        System.out.println("Visitando: " + actual);
    }

    public void atras() {
        if (!atras.isEmpty()) {
            adelante.push(actual);
            actual = atras.pop();
            System.out.println("Atras: " + actual);
        } else {
            System.out.println("No hay paginas atras");
        }
    }

    public void adelante() {
        if (!adelante.isEmpty()) {
            atras.push(actual);
            actual = adelante.pop();
            System.out.println("Adelante: " + actual);
        } else {
            System.out.println("No hay paginas adelante");
        }
    }

    public void mostrarActual() {
        System.out.println("Pagina actual: " + actual);
    }

    public static void main(String[] args) {
        HistorialNavegador nav = new HistorialNavegador();

        nav.visitar("google.com");
        nav.visitar("youtube.com");
        nav.visitar("github.com");

        nav.atras();
        nav.atras();
        nav.adelante();

        nav.mostrarActual();
    }
}