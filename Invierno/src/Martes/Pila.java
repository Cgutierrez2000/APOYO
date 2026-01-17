/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Martes;

/**
 *
 * @author HP
 */
public class Pila {

    private int[] pila;
    private int tope;
    private int max;

    public Pila(int tamaño) {
        if (tamaño <= 0) {
            throw new IllegalArgumentException("El tamaño debe ser mayor que 0");
        }
        max = tamaño;
        pila = new int[max];
        tope = -1;
    }

    public void push(int dato) {
        if (tope < max - 1) {
            pila[++tope] = dato;
        } else {
            System.out.println("pila llena");
        }
    }

    public int pop() {
        if (tope >= 0) {
            return pila[tope--];
        } else {
// Opciones:
// a) devolver un valor sentinel
// return -1;
// b) lanzar excepción
            throw new RuntimeException("Pila vacía");
        }
    }

    public void mostrar() {
        if (tope == -1) {
            System.out.println("pila vacia");
        } else {
            for (int i = tope; i >= 0; i--) {
                System.out.print(pila[i] + " ");
            }
            System.out.println();
        }
    }

// 1 numero de elementos de profundidad
    public int profundidad() {
        return tope + 1;
    }

// 2 elemento del fondo
    public int fondo() {
        if (tope >= 0) {
            return pila[0];
        } else {
            System.out.println("Pila Vacia");
            return -1;
        }
    }

// 3 inversa pila
    public Pila inversa() {
        Pila invertida = new Pila(max);
        for (int i = tope; i >= 0; i--) {
            invertida.push(pila[i]);
        }
        return invertida;
    }
    public static ïla cpncatenar(Pila p1,Pila p2){
    Pila nueva= new Pila(p1.max + p2.max);
    for (int )}

}
