/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Jueves;

/**
 *
 * @author HP
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        MultiCola multiCola=new MultiCola(12,3);
        System.out.println("Encolar en cola 0....");
        multiCola.encolar(10,0);
        multiCola.encolar(20,0);
        multiCola.encolar(30,0);
        
        System.out.println("Encolar en cola 1....");
        multiCola.encolar(100,1);
        multiCola.encolar(200,1);
        
        System.out.println("Encolar en cola 2....");
        multiCola.encolar(1000,2);
        multiCola.encolar(2000,2);
        multiCola.encolar(3000,2);
        
       System.out.println("desencolando desde la cola 0y 2");
       int  v1=multiCola.desencolar(0);
       int v2= multiCola.desencolar(2);
       System.out.println("Elemento desencolado de cola 0:"+v1);
       System.out.println("Elemento desencolado de cola 0:"+v2);
       
       System.out.println("Estado de las colas despues de desencolar");
       multiCola.imprimirCola(0);
       multiCola.imprimirCola(1);
       multiCola.imprimirCola(2);
       
       System.out.println("vaciando completamente cola 1");
       while(!multiCola.estaVacia(1)){
       System.out.println("desencoladno la cola 1:"+multiCola.desencolar(1));}
       multiCola.desencolar(1);


      
        
    }
    
}
