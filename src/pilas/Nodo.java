/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author Axel
 */
public class Nodo {
    private int dato;
    Nodo siguiente;
    
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    
    public Nodo(int dato, Nodo sig){
        dato = dato;
        siguiente = sig;
    }
    
    public void setDato(int dato){
        dato=dato;
    }
    
    public int getDato(){
        return dato;
    }
    
    public void setSiguiente(Nodo sig){
        siguiente=sig;
    }
    
    public Nodo getSiguiente(){
        return siguiente;
    }
    
}