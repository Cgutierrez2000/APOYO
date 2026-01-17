/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Miercoles;

/**
 *
 * @author HP
 */
public class Cola {
	
	private int[] cola;
    private int frente, fin, max;

    public Cola(int tamaño) {
        max = tamaño;
        cola = new int[max];
        frente = 0;
        fin = -1;
    }

    public boolean estaVacia() {
        return fin < frente;
    }

    public boolean estaLlena() {
        return fin == max - 1;
    }

    public void encolar(int dato) {
        if (!estaLlena()) {
            cola[++fin] = dato;
        } else {
            System.out.println("Cola llena");
        }
    }
    public int desencolar() {
        if (!estaVacia()) {
            return cola[frente++];
        } else {
            System.out.println("Cola vacía");
            return -1;
        }
    }

    public void mostrar() {
        if (estaVacia()) {
            System.out.println("Cola vacía");
        } else {
            System.out.print("Cola: ");
            for (int i = frente; i <= fin; i++) {
                System.out.print(cola[i] + " ");
            }
            System.out.println();
        }
    }
    
    public int cantidad() {
    	return fin - frente + 1;
    }
    
    public void mostrarPares() {
    	int cont = 0;
    	System.out.println("Elementos Pares");
    	for(int i = frente; i <= fin; i++) {
    		if(cola[i] % 2 == 0) {
    			System.out.println(cola[i]);
    			cont ++;
    		}
    	}
    	System.out.println("Cantidad de pares: " + cont);
    }
    
    public void invetir() {
    	int i = frente, j = fin;
    	while(i< j) {
    		int aux = cola[i];
    		cola[i] = cola[j];
    		cola[j] = aux;
    		
    		i++;
    		j--;
    	}
    	System.out.println("La cola se invitio correctamente");
    }

}
