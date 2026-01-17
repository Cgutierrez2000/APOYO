/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Miercoles;

import javax.swing.JOptionPane;

public class PrincipalVen {

    public static void main(String[] args) {
        
        Cola cola = new Cola(10);
        int opcionMenu = 0;

        do {
            String menu = "\n |------------------------------|\n"
                        + " |          ° CONCEPTO DE COLA °  |\n"
                        
                        + "  1. Encolar elementos           \n"
                        + "  2. Desencolar elementos        \n"
                        + "  3. Mostrar la cola             \n"
                        + "  4. Contar elementos la cola    \n"
                        + "  5. Mostrar pares               \n"
                        + "  6. invertir elementos          \n"
                        + "  7. Salir                       \n"
                        
                        + " Escoja una opción: ";

            try {
                opcionMenu = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception e) {
                opcionMenu = 0; // opción inválida
            }

            switch (opcionMenu) {
                case 1:
                    int n = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de elementos a encolar:"));
                    for (int i = 0; i < n; i++) {
                        int x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el elemento:"));
                        cola.encolar(x);
                    }
                    break;

                case 2:
                    int eliminado = cola.desencolar();
                    if (eliminado != -1) {
                        JOptionPane.showMessageDialog(null, "Elemento eliminado: " + eliminado);
                    }
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Cola: " + colaString(cola));
                    break;

                case 4:
                    JOptionPane.showMessageDialog(null, "La cantidad de elementos es: " + cola.cantidad());
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, paresString(cola));
                    break;

                case 6:
                    cola.invetir();
                    JOptionPane.showMessageDialog(null, "Cola invertida: " + colaString(cola));
                    break;

                case 7:
                    JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
                    break;
            }
        } while (opcionMenu != 7);
    }

    // Método auxiliar para mostrar la cola como String
    private static String colaString(Cola cola) {
        StringBuilder sb = new StringBuilder();
        if (cola.estaVacia()) {
            return "Cola vacía";
        } else {
            for (int i = 0; i < cola.cantidad(); i++) {
                sb.append(cola.desencolar()).append(" ");
            }
            return sb.toString();
        }
    }

    // Método auxiliar para mostrar pares
    private static String paresString(Cola cola) {
        StringBuilder sb = new StringBuilder("Elementos pares:\n");
        int cont = 0;
        for (int i = 0; i < cola.cantidad(); i++) {
            int valor = cola.desencolar();
            if (valor % 2 == 0) {
                sb.append(valor).append("\n");
                cont++;
            }
        }
        sb.append("Cantidad de pares: ").append(cont);
        return sb.toString();
    }
}
