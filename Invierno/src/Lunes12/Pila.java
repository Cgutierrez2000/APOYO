/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lunes12;

/**
 *
 * @author HP
 */
public class Pila {

    public void buscarNodo() {
        Nodo actual = new Nodo();
        actual = primero;
        boolean encontrado = false;
        System.out.prinln("ingrese nodo modificado");
        int nodoBuscado = teclado.nextInt();
        if (primero != null && encontrdo != true) {
            while (actual != null) {
                if  {

                }
            }
        }
    }

    public void modificarNodo() {
        actual =
    }

    public void eliminarNodo() {
        Nodo actual = new Nodo();
        actual = primero;
        Nodo anterior = new Nodo();
        anterior = null;
        boolean encontrado = false;

        System.out.println("ingrese el dato que quieres eliminar");
        int nodoBuscado = teclado.nextInt();
        if (primero != null) {
            while (actual != null && encontrado != true) {
                if (actual.dato == nodoBuscado) {
                    if (actual == primero) {
                        primero = primero.siguiente;
                    } else {
                        anterior.siguiente = actual.siguiente;
                    }
                    System.out.println("nodo con el dato" + actual.dato + "se elinimo con exito");
                    encontrado = true;
                }
                anterior = actual;
                actual = actual.siguiente;
            }
            if (!encontrado) {
                System.out.println("nodo encontrado");
            }
        } else {
            System.out.println("la pila esta vacia");
        }
    }
}


