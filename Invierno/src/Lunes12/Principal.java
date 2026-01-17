/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lunes12;

/**
 *
 * @author HP
 */
public class Principal {

    public static void main(String[] args) throws Exception {
        System.out.println("elige una opcion");
        opcion = teclado.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("buscar un nodo en la fila");
                pila.buscarNodo();
                break;
            case 2:
                System.out.println("buscar un nodo en la fila");
                pila.buscarNodo();
                break;
            case 3:
                System.out.println("buscar un nodo en la fila");
                pila.modificar();
                break;
             case 4:
                System.out.println("buscar un nodo en la fila");
                pila.buscarNodo();
                break;
             case 1:
                System.out.println("buscar un nodo en la fila");
                pila.eliminar();
                break;
              
             
        }
    }

}
