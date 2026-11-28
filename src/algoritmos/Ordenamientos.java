package algoritmos;

import modelo.Expedicion;

public final class Ordenamientos {
    private Ordenamientos() {
    }

    public static final int PUNTAJE = 1, TESOROS = 2, TIEMPO = 3, CELDAS = 4;

    /**
     * Compara según criterio: negativo si a va antes que b, positivo si va después.
     * Empates: id ascendente para obtener orden determinista.
     */
    public static int comparar(Expedicion a, Expedicion b, int criterio) {
        // TODO: puntaje y tesoros descendentes; tiempo y celdas ascendentes.
        throw new UnsupportedOperationException("TODO comparar");
    }

    /** Ordenar in-place; elegir un algoritmo de fuerza bruta. */
    public static void ordenarFuerzaBruta(Expedicion[] datos, int criterio) {
        // throw new UnsupportedOperationException("TO DO ordenarFuerzaBruta");
        for (int pos = 0; pos < datos.length - 1; pos++) {
            int posElegida = pos;

            for (int i = pos + 1; i < datos.length; i++) {
                if (comparar(datos[i], datos[posElegida], criterio) < 0) {
                    posElegida = i;
                }
            }

            if (posElegida != pos) {
                Expedicion auxiliar = datos[pos];
                datos[pos] = datos[posElegida];
                datos[posElegida] = auxiliar;
            }
        }
    }

    /** Ordenar in-place; elegir Heap Sort, Quick Sort o Merge Sort. */
    public static void ordenarDivideVenceras(Expedicion[] datos, int criterio) {
        throw new UnsupportedOperationException("TODO ordenarDivideVenceras");
    }
}
