/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2;

/**
 *
 * @author Danie
 */
public class NODO {
    private int dato;
    private NODO Siguiente;
    
    public NODO(int x){
        dato =x;
        Siguiente =null;
        
    
    }
    public NODO (int x, NODO sig){
        dato=x;
        Siguiente = sig;
       //difinamos nuetsra propiedades de  
    }
    public void setDato(int x){
        dato=x;
    }
    public int getDato(){
        return dato;
    }
    public void setSiguiente(NODO sig){
        Siguiente=sig;
    }
    public NODO getSiguiente(){
        return Siguiente;
    }
}
