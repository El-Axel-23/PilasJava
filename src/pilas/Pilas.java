/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas;

/**
 *
 * @author Axel
 */

public class Pilas {
    public static void main(String[] args) {

        Pila pila = new Pila();

        System.out.println("=== PRUEBA 1: isEmpty() ===");
        System.out.println("La pila está vacía: " + pila.isEmpty());

        System.out.println("\n=== PRUEBA 2: push() ===");
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Se agregaron los elementos: 10, 20, 30");
        System.out.println("La pila está vacia: " + pila.isEmpty());

        System.out.println("\n=== PRUEBA 3: peek() ===");
        System.out.println("Elemento en el tope: " + pila.peek());

        System.out.println("\n=== PRUEBA 4: pop() ===");
        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("Elemento en el nuevo tope: " + pila.peek());
        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("Elemento en el nuevo tope: " + pila.peek());

        System.out.println("\n=== PRUEBA 5: comportamiento LIFO ===");
        System.out.println("Elemento eliminado: " + pila.pop());
        System.out.println("La pila está vacia: " + pila.isEmpty());

        System.out.println("\n=== PRUEBA 6: pop() en pila vacía ===");
        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }

        System.out.println("\n=== PRUEBA 7: peek() en pila vacia ===");
        try {
            pila.peek();
        } catch (IllegalStateException e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }
}

