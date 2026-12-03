package algoritmos;

import modelo.Expedicion;

public final class Ordenamientos {
    // Constructor
    // Es privado porque no necesitamos instanciar esta clase.
    private Ordenamientos() {
    }

    public static final int PUNTAJE = 1, TESOROS = 2, TIEMPO = 3, CELDAS = 4;

    /*
     * Compara dos expediciones segun el criterio seleccionado.
     * Devuelve un numero negativo cuando la expedición "a" debe ir antes que "b",
     * positivo cuando debe va después y
     * cero cuando son equivalentes segun la comparacion.
     */
    public static int comparar(Expedicion a, Expedicion b, int criterio) {

        if (a == null || b == null) {
            throw new UnsupportedOperationException("TO DO comparar");
        }

        int resultado;

        switch (criterio) {
            case PUNTAJE:
                // mayor a menor
                resultado = Integer.compare(b.getPuntaje(), a.getPuntaje());
                break;
            case TESOROS:
                // mayor a menor
                resultado = Integer.compare(b.getTesorosRecuperados(), a.getTesorosRecuperados());
                break;
            case TIEMPO:
                // menor a mayor
                resultado = Long.compare(a.getTiempoNanos(), b.getTiempoNanos());
                break;
            case CELDAS:
                // menor a mayor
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
    // alg: Seleccion
    public static void ordenarFuerzaBruta(Expedicion[] datos, int criterio) {

        if (datos == null) {
            throw new UnsupportedOperationException("TO DO ordenarFuerzaBruta");
        }

        // El primero "for" indica la posicion que se esta ordenando.
        for (int pos = 0; pos < datos.length - 1; pos++) {

            int posElegida = pos;

            // El segundo "for" busca el elemento que debe ocupar esa posicion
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
        
        // Caso base: cuando inicio >= fin, 
        // porque el segmento contiene uno o ningún elemento.
        
        if (inicio < fin) {
            // Caso recursivo: cuando inicio < fin, se realiza la particion 
            // y se ordenan recursivamente los segmentos izquierdo y derecho.
            int pivote = particionar(datos, inicio, fin, criterio);
            quickSort(datos, inicio, pivote - 1, criterio);
            quickSort(datos, pivote + 1, fin, criterio);
        }
    }

    /*
    Selecciona el elemento central como pivote y lo intercambia con el ultimo elemento.

    Despues recorre el segmento y coloca antes del pivote los elementos que deben ir primero segun el criterio.

    luego, coloca el pivote en su posición definitiva y devuelve su indice.
    */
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
