/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ColaCircular;

/**
 *
 * @author HP
 */
public class ColaCircular {
    public ColaCircular(){
        datos =new int[CAPACIDAD];
    
    inicio=0;
    fin=0;
    numElementos=0;}
    
    public boolean estaVacia(){
    return numElementos==0;} 
    
    
    public boolena estaLlena(){
    return numElementos==CAPACIDAD;
    }
    
    public void encolar(int elemento){
    if (estaLlena()){
    System.out.println("cola circualr llena no se puede encolar");
    return;
    }
    datos[fin]=elemento;
    fin=(fin+1)% CAPACIDAD;
    numElementos++;}
    
    public int desencolar(){
    if(estaVacia()){
    System.out.println("cola circualr vacia no se puede desencoalr");
    }
    int aux=datos[inicio];
    inicio=(inicio +1)%CAPACIDAD;
    numElementos--;
    return aux;}
    public void imprimirCola(){
    is}
    
    
}
