package app;

import modelo.*;
import datos.DatosIniciales;
import algoritmos.*;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Ciudad ciudad = crearCiudad();
        Explorador[] exploradores = crearExploradores();
        ArrayList<Expedicion> expediciones = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("1. Mostrar Mapa");
            System.out.println("2. Informe");
            System.out.println("3. Explorar");
            System.out.println("4. Ordenar");
            System.out.println("5. Medir y Comparar Tiempos de Algoritmos");
            System.out.println("6. Crear mapa personalizado");
            System.out.println("7. Crear mapa aleatorio");
            System.out.println("8. Consultar un sector del mapa");
            System.out.println("9. Modificar una celda del mapa");
            System.out.println("0. Salir");
            opcion = leerEntero(teclado, "Opción: ", 0, 9);
            switch (opcion) {
                case 1:
                    System.out.println("");
                    ciudad.mostrarMapa();
                    System.out.println("");
                    break;
                case 2:
                    // Genera el informe con los datos actuales.
                    ciudad.informeGeneral();
                    // Muestra el informe.
                    System.out.println(ciudad.getUltimoInforme());
                    break;
                case 3:
                    menuExplorar(teclado, ciudad, exploradores, expediciones);
                    break;
                case 4:
                    menuOrdenar(teclado, expediciones);
                    break;
                case 5:
                    // muestra el testeo de los algoritmos de ordenamientos
                    testeoExpediciones();
                    break;
                case 6:
                    // solicita las dimensiones de la matriz
                    ciudad = menuCrearCiudad(teclado);
                    break;
                case 7:
                    // crea un mapa aleatorio
                    ciudad = menuCrearCiudadAleatoria(teclado, exploradores);
                    break;
                case 8:
                    consultarCelda(ciudad, teclado);
                    break;
                case 9:
                    modificarCelda(ciudad, teclado);
                    break;
                case 0:
                    System.out.println("");
                    System.out.println("Fin");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    public static Ciudad crearCiudad() {
        return DatosIniciales.crearCiudad();
    }

    public static Explorador[] crearExploradores() {
        return DatosIniciales.crearExploradores();
    }

    private static int leerEntero(Scanner teclado, String mensaje, int min, int max) {
        while (true) {
            System.out.println(mensaje);
            if (teclado.hasNextInt()) {
                int valor = teclado.nextInt();
                teclado.nextLine();
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } else {
                teclado.nextLine();
            }
            System.out.println("");
            System.out.println("Error: debe ingresar un número entre " + min + " y " + max);
            System.out.println("");
        }
    }

    // case 3
    private static void menuExplorar(Scanner teclado, Ciudad ciudad, Explorador[] exploradores,
            ArrayList<Expedicion> expediciones) {
        System.out.println("");
        System.out.println("Exploradores:");
        for (int i = 0; i < exploradores.length; i++) {
            Explorador e = exploradores[i];
            System.out.println(e.getId() + ". " + e.getNombre() + " (" + e.getPuntaje() + " puntos) - fila "
                    + e.getFila() + ", columna " + e.getColumna());
        }
        int numero = leerEntero(teclado, "Seleccion un explorador (1-" + exploradores.length + "): ", 1,
                exploradores.length);
        Explorador explorador = exploradores[numero - 1];

        Expedicion exp = explorar(ciudad, explorador, expediciones.size() + 1);
        expediciones.add(exp);

        System.out.println("");
        System.out.println("Explorador: " + explorador.getNombre());
        System.out.println("Tesoros encontrados: " + exp.getTesorosRecuperados());
        System.out.println("Celdas visitadas: " + exp.getCeldasVisitadas());
        System.out.println("Puntaje: " + exp.getPuntaje());
        System.out.println("Tiempo (ns): " + exp.getTiempoNanos());
        System.out.println("");
    }

    // case 4 parte 1
    private static void menuOrdenar(Scanner teclado, ArrayList<Expedicion> expediciones) {
        if (expediciones.isEmpty()) {
            System.out.println("");
            System.out.println("No hay expediciones para ordenar.");
            System.out.println("");
        } else {
            System.out.println("");
            System.out.println("Criterio:");
            System.out.println("1. Mayor puntaje");
            System.out.println("2. Mayor cantidad de tesoros");
            System.out.println("3. Menor tiempo");
            System.out.println("4. Menor cantidad de celdas");
            int criterio = leerEntero(teclado, "Criterio :", 1, 4);

            System.out.println("");
            System.out.println("Algoritmo:");
            System.out.println("1. Selección (fuerza bruta)");
            System.out.println("2. QuickSort (divide y vencerás)");
            int algoritmo = leerEntero(teclado, "Algoritmo :", 1, 2);

            Expedicion[] datos = expediciones.toArray(new Expedicion[0]);
            if (algoritmo == 1) {
                Ordenamientos.ordenarFuerzaBruta(datos, criterio);
            } else {
                Ordenamientos.ordenarDivideVenceras(datos, criterio);
            }
            System.out.println("");
            mostrarExpediciones(datos);
        }
    }

    // case 4 parte 2
    private static void mostrarExpediciones(Expedicion[] datos) {
        System.out.printf("%-4s %-11s %-8s %-8s %-8s %-12s%n", "ID", "Explorador", "Tesoros", "Celdas", "Puntaje",
                "Tiempo(ns)");
        for (int i = 0; i < datos.length; i++) {
            Expedicion e = datos[i];
            System.out.printf("%-4s %-11s %-8s %-8s %-8s %-12s%n", e.getId(), e.getExploradorId(),
                    e.getTesorosRecuperados(), e.getCeldasVisitadas(), e.getPuntaje(), e.getTiempoNanos());
        }
        System.out.println("");
    }

    // case 3 parte 1
    public static Expedicion explorar(Ciudad ciudad, Explorador explorador, int idExpedicion) {

        if (ciudad == null || explorador == null)
            throw new UnsupportedOperationException("TODO explorar");

        boolean[][] visitadas = new boolean[ciudad.getFilas()][ciudad.getColumnas()];
        int[] contadorVisitadas = new int[1];

        // guardar el puntaje anterior.
        int puntajeAnterior = explorador.getPuntaje();

        long inicio = System.nanoTime();

        int tesoros = explorarDesde(ciudad, explorador, visitadas, explorador.getFila(), explorador.getColumna(),
                contadorVisitadas);

        long tiempo = System.nanoTime() - inicio;
        for (int f = 0; f < ciudad.getFilas(); f++) {
            for (int c = 0; c < ciudad.getColumnas(); c++) {
                if (visitadas[f][c]) {
                    System.out.print("🟩");
                } else if (ciudad.esTransitable(f, c)) {
                    System.out.print("⬜");
                } else {
                    System.out.print("⬛");
                }
            }
            System.out.println();
        }

        // calcula el puntaje de esta expedición.
        int puntajeExpedicion = explorador.getPuntaje() - puntajeAnterior;

        // guarda el puntaje individual.
        return new Expedicion(idExpedicion, explorador.getId(), tesoros,
                contadorVisitadas[0], puntajeExpedicion, tiempo);
    }

    // case 3 parte 2
    /** El auxiliar debe incluir casos base y cuatro llamadas recursivas. */
    private static int explorarDesde(Ciudad ciudad, Explorador explorador, boolean[][] visitadas, int fila, int columna,
            int[] contadorVisitadas) {
        
        if (ciudad == null || explorador == null
                || visitadas == null || contadorVisitadas == null) {
            throw new UnsupportedOperationException("TODO explorarDesde");
        }
        
        int tesorosAlcanzables = 0;
        
        if (ciudad.esTransitable(fila, columna) && !visitadas[fila][columna]) {
            visitadas[fila][columna] = true;
            contadorVisitadas[0]++;
            Sector sectorActual = ciudad.getSector(fila, columna);
            if (sectorActual.esTesoro()) {
                explorador.registrarTesoro(sectorActual.getValor());
                tesorosAlcanzables++;
            } else if (sectorActual.esTrampa()) {
                explorador.registrarTrampa(sectorActual.getValor());
            }
            // casos recursivos, arriba, abajo, izquierda, derecha
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila - 1, columna, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila + 1, columna, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila, columna - 1, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila, columna + 1, contadorVisitadas);
        }
        return tesorosAlcanzables;
    }

    // case 5 parte 3
    // Mide y devuelve el promedio.
    public static double medirPromedioMs(Expedicion[] arr, int criterio, boolean usarSeleccion) {
        // el enunciado pide 5 veces
        int repeticiones = 5;
        long totalNanos = 0;

        for (int rep = 0; rep < repeticiones; rep++) {

            Expedicion[] copia = new Expedicion[arr.length];

            for (int i = 0; i < arr.length; i++) {
                copia[i] = arr[i];
            }

            long inicio = System.nanoTime();

            if (usarSeleccion) {
                Ordenamientos.ordenarFuerzaBruta(copia, criterio);
            } else {
                Ordenamientos.ordenarDivideVenceras(copia, criterio);
            }

            long fin = System.nanoTime();

            totalNanos = totalNanos + (fin - inicio);
        }

        double totalMilisegundos = totalNanos / 1000000.0;

        return totalMilisegundos / repeticiones;
    }

    // case 5 parte 1
    // Genera y prepara las muestras.
    public static void testeoExpediciones() {

        int[] cantidades = { 100, 500, 1000, 2000, 5000 };
        String[] situaciones = { "ordenados", "inversos", "desordenados" };

        double[][] msSeleccion = new double[situaciones.length][cantidades.length];
        double[][] msQuickSort = new double[situaciones.length][cantidades.length];

        for (int i = 0; i < cantidades.length; i++) {

            Expedicion[] muestra = DatosIniciales.crearExpediciones(cantidades[i], 2026);

            // Datos desordenados
            msSeleccion[2][i] = medirPromedioMs(muestra, Ordenamientos.PUNTAJE, true);
            msQuickSort[2][i] = medirPromedioMs(muestra, Ordenamientos.PUNTAJE, false);

            // Datos ordenados
            Ordenamientos.ordenarDivideVenceras(muestra, Ordenamientos.PUNTAJE);
            msSeleccion[0][i] = medirPromedioMs(muestra, Ordenamientos.PUNTAJE, true);
            msQuickSort[0][i] = medirPromedioMs(muestra, Ordenamientos.PUNTAJE, false);

            // Datos en orden inverso
            Expedicion[] inversa = new Expedicion[muestra.length];

            for (int pos = 0; pos < muestra.length; pos++) {
                inversa[pos] = muestra[muestra.length - 1 - pos];
            }

            msSeleccion[1][i] = medirPromedioMs(inversa, Ordenamientos.PUNTAJE, true);
            msQuickSort[1][i] = medirPromedioMs(inversa, Ordenamientos.PUNTAJE, false);
        }

        // Muestra una tabla por situacion
        for (int s = 0; s < situaciones.length; s++) {
            System.out.println("");
            System.out.println("=== Datos " + situaciones[s] + " ===");
            System.out.printf("%-10s %-18s %-18s%n", "Cantidad", "Seleccion(ms)", "QuickSort(ms)");

            for (int i = 0; i < cantidades.length; i++) {
                System.out.printf("%-10d %-18.3f %-18.3f%n", cantidades[i], msSeleccion[s][i], msQuickSort[s][i]);
            }
        }
        System.out.println("");
    }

    // case 6 parte 1
    // lee, valida y devuelve un entero positivo.
    public static int leerEnteroPositivo(Scanner teclado) {

        int valor = 0;

        do {
            if (teclado.hasNextInt()) {
                valor = teclado.nextInt();
                teclado.nextLine();
            } else {
                teclado.nextLine();
                valor = 0;
            }

            if (valor <= 0) {
                System.out.println("Error: ingrese un número mayor que cero.");
            }

        } while (valor <= 0);

        return valor;
    }

    // case 6 parte 2
    // crea la matriz y carga sus sectores.
    public static Ciudad menuCrearCiudad(Scanner teclado) {

        System.out.println("");
        System.out.print("Ingrese una cantidad de filas: ");
        int filas = leerEnteroPositivo(teclado);

        System.out.print("Ingrese una cantidad de columnas: ");
        int columnas = leerEnteroPositivo(teclado);

        Ciudad nuevaCiudad = Ciudad.crearCiudadPersonalizada(filas, columnas);

        System.out.println("Ciudad creada correctamente.");
        System.out.println("");
        return nuevaCiudad;
    }

    // case 7 parte 1
    // Pide las dimensiones y devuelve una ciudad aleatoria
    public static Ciudad menuCrearCiudadAleatoria(Scanner teclado, Explorador[] exploradores) {

        System.out.println("");
        int filas = leerEntero(teclado, "Cantidad de filas (3-50): ", 2, 50);
        int columnas = leerEntero(teclado, "Cantidad de columnas(3-50): ", 2, 50);

        Random random = new Random();
        Ciudad nueva = crearCiudadAleatoria(filas, columnas, exploradores.length, random);
        ubicarExploradores(nueva, exploradores);

        System.out.println("Ciudad aleatoria creada correctamente.");
        System.out.println("");
        return nueva;
    }

    // case 7 parte 2
    // Sortea el contenido de cada celda
    public static Ciudad crearCiudadAleatoria(int filas, int columnas, int cantidadInicios, Random random) {
        Ciudad ciudad = new Ciudad(filas, columnas);
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int sorteo = random.nextInt(100);
                Sector sector;

                if (sorteo < 20) {
                    sector = null;
                } else if (sorteo < 28) {
                    sector = new Sector(Sector.TESORO, 10);
                } else if (sorteo < 35) {
                    sector = new Sector(Sector.TRAMPA, 4);
                } else {
                    sector = new Sector(Sector.LIBRE, 0);
                }

                ciudad.modificar(f, c, sector);
            }
        }

        int colocados = 0;
        while (colocados < cantidadInicios) {
            int f = random.nextInt(filas);
            int c = random.nextInt(columnas);
            Sector actual = ciudad.getSector(f, c);
            if (actual == null || actual.getTipo() != Sector.INICIO) {
                ciudad.modificar(f, c, new Sector(Sector.INICIO, 0));
                colocados++;
            }
        }

        return ciudad;
    }

    // case 7 parte 3
    // coloca cada explorador en una celda transitable al azar
    private static void ubicarExploradores(Ciudad ciudad, Explorador[] exploradores) {
        int siguiente = 0;
        for (int f = 0; f < ciudad.getFilas(); f++) {
            for (int c = 0; c < ciudad.getColumnas(); c++) {
                Sector sector = ciudad.getSector(f, c);
                if (sector != null && sector.getTipo() == Sector.INICIO && siguiente < exploradores.length) {
                    exploradores[siguiente].cambiarPosicion(f, c);
                    siguiente++;
                }
            }
        }
    }

    // case 8
    public static void consultarCelda(Ciudad ciudad, Scanner teclado) {

        String filString = "Ingrese una fila (0 al " + String.valueOf(ciudad.getFilas() - 1) + "): ";
        String colString = "Ingrese una columnas (0 al " + String.valueOf(ciudad.getColumnas() - 1) + "): ";

        System.out.println("");

        int fil = leerEntero(teclado, filString,
                0, ciudad.getFilas() - 1);

        int col = leerEntero(teclado, colString,
                0, ciudad.getColumnas() - 1);

        Sector actual = ciudad.getSector(fil, col);

        if (actual == null) {
            System.out.println("Muro");

        } else if (actual.esTesoro()) {
            System.out.println("Tesoro");
            System.out.println("Recompensa: " + actual.getValor());

        } else if (actual.esTrampa()) {
            System.out.println("Trampa");
            System.out.println("Penalización: " + actual.getValor());

        } else if (actual.getTipo() == Sector.INICIO) {
            System.out.println("Punto de inicio");

        } else {
            System.out.println("Camino libre");
        }
        System.out.println("");
    }

    // case 9
    public static void modificarCelda(Ciudad ciudad, Scanner teclado) {

        String filString = "Ingrese una fila (0 al " + String.valueOf(ciudad.getFilas() - 1) + "): ";
        String colString = "Ingrese una columnas (0 al " + String.valueOf(ciudad.getColumnas() - 1) + "): ";

        System.out.println("");

        int fil = leerEntero(teclado, filString,
                0, ciudad.getFilas() - 1);

        int col = leerEntero(teclado, colString,
                0, ciudad.getColumnas() - 1);

        System.out.println("Seleccione el nuevo contenido:");
        System.out.println("0. Punto de inicio");
        System.out.println("1. Camino libre");
        System.out.println("2. Tesoro");
        System.out.println("3. Trampa");
        System.out.println("4. Muro");

        int opcion = leerEntero(teclado, "Opción: ", 0, 4);

        Sector nuevo;

        if (opcion == 4) {
            nuevo = null;

        } else if (opcion == Sector.TESORO) {
            nuevo = new Sector(Sector.TESORO, 10);

        } else if (opcion == Sector.TRAMPA) {
            nuevo = new Sector(Sector.TRAMPA, 4);

        } else {
            nuevo = new Sector(opcion, 0);
        }

        ciudad.modificar(fil, col, nuevo);

        System.out.println("Celda modificada correctamente.");
        System.out.println("");
    }
}