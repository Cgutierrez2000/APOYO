/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ColaNodo;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Cola {

    Nodo primero;
    Nodo ultimo;
    Scanner teclado = new Scanner(System.in);

    public Cola() {
        primero = null;
        ultimo = null;
    }

    public void insertarNodo() {
        Nodo nuevo = new Nodo();
        System.out.println("ingrese dato para nodo");
        nuevo.dato = teclado.nextInt();
        if (primero == null) {
            primero = nuevo;
            primero.siguiente = null;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            nuevo.siguiente = null;
            ultimo = nuevo;
        }
        System.out.println("nodo ingresado con exito");
    }

    public void desplegarCola() {
        Nodo actual = new Nodo();
        actual = primero;
        if (primero != null) {
            while (actual != null) {
                System.out.println(" " + actual.dato);
                actual = actual.siguiente;
            }
        } else {
            System.out.println("la cola esta vacia");
        }
    }
    

}
