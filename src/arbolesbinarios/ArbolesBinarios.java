/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package arbolesbinarios;

/**
 *
 * @author mkjmkl
 */
public class ArbolesBinarios {
    public static void main(String[] args) {
        Arbol miArbol = new Arbol();
        miArbol.InsertarNodo(8);
        miArbol.InsertarNodo(7);
        miArbol.InsertarNodo(14);
        miArbol.InsertarNodo(14); // Duplicado, no se inserta
        miArbol.InsertarNodo(22);
        miArbol.InsertarNodo(3);

        System.out.println("¿Está en el árbol el 8? " + miArbol.BuscarNodo(8));

        System.out.println("\nRecorrido Inorden:");
        miArbol.Inorden(miArbol.raiz);

        System.out.println("\nRecorrido Preorden:");
        miArbol.Preorden(miArbol.raiz);

        System.out.println("\nRecorrido Postorden:");
        miArbol.Postorden(miArbol.raiz);
    }
}


