package com.mycompany.main;

public class BusquedaBinaria {

    // Búsqueda binaria en arreglo unidimensional
    public int buscarEnteroArray(int[] arreglo, int valorBuscado) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == valorBuscado) {
                return medio;
            } else if (arreglo[medio] < valorBuscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1; // No encontrado
    }

    // Búsqueda binaria en matriz 2D tratada como array plano
    public void buscarEnteroMatriz(int[][] matriz, int objetivo) {
        int filas = matriz.length;
        int columnas = matriz[0].length;

        int inicio = 0;
        int fin = filas * columnas - 1;

        boolean encontrado = false;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int f = medio / columnas;
            int c = medio % columnas;

            if (matriz[f][c] == objetivo) {
                System.out.println("En la matriz, el elemento encontrado está en la posición [" + f + "][" + c + "]");
                encontrado = true;
                break;
            } else if (matriz[f][c] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        if (!encontrado) {
            System.out.println("El elemento " + objetivo + " no se encuentra en la matriz.");
        }
    }
}
