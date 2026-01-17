/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Miercoles;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
	    Cola cola = new Cola(10);
	    int opcionMenu = 0;

	    do
	    {
	        System.out.println("\n |----------------------------------------------------------------|");
	        System.out.println(" |          ° CONCEPTO DE COLA °         							|");
	        System.out.println(" |--------------------------------|---------------------------------|");
	        System.out.println(" | 1. Encolar elementos           | 4. Contar los elementos         |");
	        System.out.println(" | 2. Desencolar elementos        | 5. Mostrar los elementos pares  |");
	        System.out.println(" | 3. Mostrar la cola          	  | 6. Invertir la cola     		|");
	        System.out.println(" | 7. Salir				|				     			    |");
	        System.out.println(" |--------------------------------|---------------------------------|");
	        System.out.print(" Escoja una Opción: ");
	        opcionMenu = teclado.nextInt();

	        switch (opcionMenu)
	        {
	            case 1:
	                System.out.println("\n\n CANTIDAD DE ELEMENTOS A ENCOLAR \n");
	                int n = teclado.nextInt();
	                for (int i = 0; i< n; i++) {
	                	System.out.print("Ingrese los elementos:  ");
	                	int x = teclado.nextInt();
	                	cola.encolar(x);
	                	//cola.encolar(teclado.nextInt());
	                }
	                break;

	            case 2:
	            	int eliminado = cola.desencolar();
	            	if(eliminado != -1) {
	            		System.out.println("Elemento eliminado " + eliminado);
	            	}
	                break;

	            case 3:
	            	System.out.println("Mostrar la cola");
	            	cola.mostrar();
	                
	                break;

	            case 4:
	                System.out.println("La cantidad de elementos es: " + cola.cantidad());
	                break;

	            case 5:
	                cola.mostrarPares();
	                break;

	            case 6:
	                cola.invetir();
	                cola.mostrar();
	                break;

	            default:
	                System.out.println("\n\n Opcion No Valida \n");
	                break;
	        }
	    }
	    while (opcionMenu != 7);
	}
		


}

