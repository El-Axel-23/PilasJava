/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author Axel
 */
public class Pila {
    private Nodo tope;
    
    public Pila(){
        this.tope = null;
    }
    
    public void push(int dato){
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(tope);
        tope = nuevo;
    }
    
    public boolean isEmpty() {
        return tope == null;
    }
    
    public int pop(){
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        int dato = tope.getDato();
        tope = tope.getSiguiente();
        return dato;
    }
    
    public int peek(){
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.getDato();
    }
}
