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

        if (a == null || b == null) {
            throw new UnsupportedOperationException("TO DO comparar");
        }

        int resultado;

        switch (criterio) {
            case PUNTAJE:
                resultado = Integer.compare(b.getPuntaje(), a.getPuntaje());
                break;
            case TESOROS:
                resultado = Integer.compare(b.getTesorosRecuperados(), a.getTesorosRecuperados());
                break;
            case TIEMPO:
                resultado = Long.compare(a.getTiempoNanos(), b.getTiempoNanos());
                break;
            case CELDAS:
                resultado = Integer.compare(a.getCeldasVisitadas(), b.getCeldasVisitadas());
                break;
            default:
                throw new IllegalArgumentException("Criterio desconocido: " + criterio);
        }
        if (resultado == 0) {
            resultado = Integer.compare(a.getId(), b.getId());
        }
        return resultado;
    }

    /** Ordenar in-place; elegir un algoritmo de fuerza bruta. */
    public static void ordenarFuerzaBruta(Expedicion[] datos, int criterio) {

        if (datos == null) {
            throw new UnsupportedOperationException("TO DO ordenarFuerzaBruta");
        }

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
    // quicksort
    public static void ordenarDivideVenceras(Expedicion[] datos, int criterio) {
        if (datos == null) {
            throw new UnsupportedOperationException("TO DO ordenarDivideVenceras");
        }
        quickSort(datos, 0, datos.length - 1, criterio);
    }

    private static void quickSort(Expedicion[] datos, int inicio, int fin, int criterio) {
        if (inicio < fin) {
            int pivote = particionar(datos, inicio, fin, criterio);
            quickSort(datos, inicio, pivote - 1, criterio);
            quickSort(datos, pivote + 1, fin, criterio);
        }
    }

    private static int particionar(Expedicion[] datos, int inicio, int fin, int criterio) {
        intercambiar(datos, (inicio + fin) / 2, fin);
        Expedicion pivote = datos[fin];
        int i = inicio;
        for (int j = inicio; j < fin; j++) {
            if (comparar(datos[j], pivote, criterio) < 0) {
                intercambiar(datos, i, j);
                i++;
            }
        }
        intercambiar(datos, i, fin);
        return i;
    }

    private static void intercambiar(Expedicion[] datos, int i, int j) {
        Expedicion aux = datos[i];
        datos[i] = datos[j];
        datos[j] = aux;
    }
}
