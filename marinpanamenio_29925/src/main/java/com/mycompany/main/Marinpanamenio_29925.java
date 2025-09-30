package com.mycompany.main;

public class Marinpanamenio_29925 {
    public static void main(String[] args) {
        BusquedaBinaria buscar = new BusquedaBinaria();

        // Arreglo unidimensional para prueba
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15, 17};

        // Matriz bidimensional para prueba
        int[][] matriz = {
            {1, 3, 5},
            {7, 9, 11},
            {13, 15, 17}
        };

        int a_buscar = 17;

        // Búsqueda en arreglo unidimensional
        int posicion = buscar.buscarEnteroArray(arreglo, a_buscar);
        if (posicion != -1) {
            System.out.println("En el arreglo, el valor " + a_buscar + " está en la posición " + posicion);
        } else {
            System.out.println("No se encontró el valor " + a_buscar + " en el arreglo.");
        }

        // Búsqueda en matriz bidimensional
        buscar.buscarEnteroMatriz(matriz, a_buscar);
    }
}
