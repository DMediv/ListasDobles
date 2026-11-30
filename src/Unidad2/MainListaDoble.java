/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2;

/**
 *
 * @author Danie
 */
public class MainListaDoble {
    public static void mostrar(String titulo, ListaDoble lista) {
        if (!titulo.isEmpty()) {
            System.out.println(titulo);
        }
        System.out.println("   Adelante: " + lista);
        System.out.println("   Atras:    " + lista.imprimirReversa());
        if (lista.estaVacia()) {
            System.out.println("   Tamanio: 0 | cabeza: null | cola: null");
        } else {
            System.out.println("   Tamanio: " + lista.getTamanio()
                    + " | cabeza: " + lista.ObtenerNODO(0).getDato()
                    + " | cola: " + lista.ObtenerNODO(lista.getTamanio() - 1).getDato());
        }
    }

    /**
     * Método principal donde se realizan las pruebas.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        ListaDoble lista = new ListaDoble();

        System.out.println("===== PRUEBAS LISTA DOBLE =====");
        mostrar("Lista recien creada:", lista);

        //---------------- insertarEnPosicion ----------------
        System.out.println("\n--- insertarEnPosicion ---");
        lista.insertarEnPosicion(0, 20);
        mostrar("insertarEnPosicion(0, 20) con lista vacia:", lista);
        lista.insertarEnPosicion(0, 10);
        mostrar("insertarEnPosicion(0, 10) al inicio:", lista);
        lista.insertarEnPosicion(2, 40);
        mostrar("insertarEnPosicion(2, 40) al final:", lista);
        lista.insertarEnPosicion(2, 30);
        mostrar("insertarEnPosicion(2, 30) en medio:", lista);
        lista.insertarEnPosicion(4, 50);
        mostrar("insertarEnPosicion(4, 50) al final:", lista);
        try {
            lista.insertarEnPosicion(9, 99);
        } catch (IllegalStateException e) {
            System.out.println("insertarEnPosicion(9, 99) -> Error: " + e.getMessage());
        }

        //---------------- eliminarEnPosicion ----------------
        System.out.println("\n--- eliminarEnPosicion ---");
        System.out.println("Eliminado: " + lista.eliminarEnPosicion(2));
        mostrar("eliminarEnPosicion(2) en medio:", lista);
        System.out.println("Eliminado: " + lista.eliminarEnPosicion(0));
        mostrar("eliminarEnPosicion(0) la cabeza:", lista);
        System.out.println("Eliminado: " + lista.eliminarEnPosicion(lista.getTamanio() - 1));
        mostrar("eliminarEnPosicion(ultima) la cola:", lista);
        try {
            lista.eliminarEnPosicion(-1);
        } catch (IllegalStateException e) {
            System.out.println("eliminarEnPosicion(-1) -> Error: " + e.getMessage());
        }
        try {
            lista.eliminarEnPosicion(lista.getTamanio());
        } catch (IllegalStateException e) {
            System.out.println("eliminarEnPosicion(tamanio) -> Error: " + e.getMessage());
        }

        //---------------- eliminarPorValor ----------------
        System.out.println("\n--- eliminarPorValor ---");
        lista.InsertarFinal(60);
        lista.InsertarFinal(70);
        lista.insertarInicio(5);
        mostrar("Lista antes de eliminar por valor:", lista);
        System.out.println("eliminarPorValor(40) en medio: " + lista.eliminarPorValor(40));
        mostrar("", lista);
        System.out.println("eliminarPorValor(5) la cabeza: " + lista.eliminarPorValor(5));
        mostrar("", lista);
        System.out.println("eliminarPorValor(70) la cola: " + lista.eliminarPorValor(70));
        mostrar("", lista);
        System.out.println("eliminarPorValor(999) no existe: " + lista.eliminarPorValor(999));
        mostrar("", lista);

        //---------------- eliminarUltimo ----------------
        System.out.println("\n--- eliminarUltimo ---");
        System.out.println("eliminarUltimo(): " + lista.eliminarUltimo());
        mostrar("", lista);
        System.out.println("eliminarUltimo(): " + lista.eliminarUltimo());
        mostrar("Un solo elemento eliminado, la lista queda vacia:", lista);
        System.out.println("eliminarUltimo() con lista vacia: " + lista.eliminarUltimo());

        //---------------- insertarOrdenado ----------------
        System.out.println("\n--- insertarOrdenado ---");
        int[] datos = {45, 12, 78, 3, 33, 90, 12, 1};
        for (int i = 0; i < datos.length; i++) {
            lista.insertarOrdenado(datos[i]);
            mostrar("insertarOrdenado(" + datos[i] + "):", lista);
        }

        //---------------- metodos anteriores corregidos ----------------
        System.out.println("\n--- eliminarInicio y actualizar ---");
        System.out.println("eliminarInicio(): " + lista.eliminarInicio());
        mostrar("", lista);
        lista.actualizar(0, 2);
        mostrar("actualizar(0, 2):", lista);

        //---------------- combinando metodos ----------------
        System.out.println("\n--- Combinando metodos sobre la lista ordenada ---");
        lista.eliminarPorValor(12);
        lista.eliminarEnPosicion(0);
        lista.eliminarUltimo();
        mostrar("eliminarPorValor(12), eliminarEnPosicion(0), eliminarUltimo():", lista);
        lista.insertarOrdenado(50);
        mostrar("insertarOrdenado(50) sigue ordenando bien:", lista);
    }
}
