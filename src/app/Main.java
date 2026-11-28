package app;
import modelo.*;
import datos.DatosIniciales;
import algoritmos.*;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Ciudad ciudad=crearCiudad();
        Explorador[] exploradores=crearExploradores();
        ArrayList<Expedicion> expediciones=new ArrayList<>();
        Scanner teclado=new Scanner(System.in);
        int opcion;
        do{
            System.out.println("1. Mostrar Mapa");
            System.out.println("2. Informe");
            System.out.println("3. Explorar");
            System.out.println("4. Ordenar");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion=leerEntero(teclado, "Opción: ", 0, 4);
            switch(opcion){
                case 1 :
                     ciudad.mostrarMapa();
                     break;
                case 2 :
                     ciudad.informeGeneral();
                     break;
                case 3 :
                    menuExplorar(teclado, ciudad, exploradores, expediciones);
                    break;
                case 4 : 
                    menuOrdenar(teclado, expediciones);
                    break;
                
                case 0 : System.out.println("Fin");
                break;
                default: System.out.println("Opción inválida");
            }
        }while(opcion!=0);
    }



    public static Ciudad crearCiudad(){
        return DatosIniciales.crearCiudad();
    }

    public static Explorador[] crearExploradores(){
        return DatosIniciales.crearExploradores();
    }


    private static int leerEntero(Scanner teclado, String mensaje, int min, int max){
        while(true){
            System.out.println(mensaje);
            if(teclado.hasNextInt()){
                int valor = teclado.nextInt();
                teclado.nextLine();
                if(valor>=min && valor<=max){
                    return valor;
                }
            }else{
                teclado.nextLine();
            }
            System.out.println("Error: debe ingresar un número entre " + min + " y " + max);
        }
    }

    private static void menuExplorar(Scanner teclado, Ciudad ciudad, Explorador[] exploradores, ArrayList<Expedicion> expediciones){
        System.out.println("Exploradores:");
        for(int i=0; i<exploradores.length; i++){
            Explorador e = exploradores[i];
            System.out.println(e.getId() + ". " + e.getNombre() + " (" + e.getPuntaje() + " puntos)");
        }
        int numero = leerEntero(teclado, "Explorador (1-" + exploradores.length + "): ", 1, exploradores.length);
        Explorador explorador = exploradores[numero-1];

        Expedicion exp = explorar(ciudad, explorador, expediciones.size()+1);
        expediciones.add(exp);

        System.out.println("Explorador: " + explorador.getNombre());
        System.out.println("Tesoros encontrados: " + exp.getTesorosRecuperados());
        System.out.println("Celdas visitadas: " + exp.getCeldasVisitadas());
        System.out.println("Puntaje: " + exp.getPuntaje());
        System.out.println("Tiempo (ns): " + exp.getTiempoNanos());
    }

    private static void menuOrdenar(Scanner teclado, ArrayList<Expedicion> expediciones) {
        if(expediciones.isEmpty()){
            System.out.println("No hay expediciones para ordenar.");
            return;
        }

        System.out.println("Criterio:");
        System.out.println("1. Mayor puntaje");
        System.out.println("2. Mayor cantidad de tesoros");
        System.out.println("3. Menor tiempo");
        System.out.println("4. Menor cantidad de celdas");
        int criterio = leerEntero(teclado, "Criterio :", 1, 4);
        
        System.out.println("Algoritmo:");
        System.out.println("1. Inserción (fuerza bruta)");
        System.out.println("2. QuickSort (divide y vencerás)");
        int algoritmo = leerEntero(teclado, "Algoritmo :", 1, 2);

        Expedicion[] datos = expediciones.toArray(new Expedicion[0]);
        if(algoritmo == 1){
            Ordenamientos.ordenarFuerzaBruta(datos, criterio);
        } else {
            Ordenamientos.ordenarDivideVenceras(datos, criterio);
        }
        mostrarExpediciones(datos);
    }

    private static void mostrarExpediciones(Expedicion[] datos) {
        System.out.printf("%-4s %-11s %-8s %-8s %-8s %-12s%n", "ID", "Explorador", "Tesoros", "Celdas", "Puntaje", "Tiempo(ns)");
        for (int i=0; i < datos.length; i++){
            Expedicion e = datos[i];
            System.out.printf("%-4s %-11s %-8s %-8s %-8s %-12s%n", e.getId(), e.getExploradorId(), e.getTesorosRecuperados(), e.getCeldasVisitadas(), e.getPuntaje(), e.getTiempoNanos());
        }
    }

    public static Expedicion explorar(Ciudad ciudad,Explorador explorador,int idExpedicion){
            boolean[][] visitadas = new boolean[ciudad.getFilas()][ciudad.getColumnas()];
            int[] contadorVisitadas = new int[1];

            long inicio = System.nanoTime();

            int tesoros = explorarDesde(ciudad, explorador, visitadas, explorador.getFila(), explorador.getColumna(), contadorVisitadas);

            long tiempo = System.nanoTime() - inicio;

            return new Expedicion(idExpedicion, explorador.getId(), tesoros, contadorVisitadas[0], explorador.getPuntaje(), tiempo);
            //throw new UnsupportedOperationException("TODO explorar");
    }
    /** El auxiliar debe incluir casos base y cuatro llamadas recursivas. */
    private static int explorarDesde(Ciudad ciudad,Explorador explorador,boolean[][] visitadas,int fila,int columna,int[] contadorVisitadas){
        int tesorosAlcanzables = 0;
        if( ciudad.esTransitable(fila, columna) && !visitadas[fila][columna]){
            visitadas[fila][columna] = true;
            contadorVisitadas[0]++;
            Sector sectorActual = ciudad.getSector(fila, columna);
            if(sectorActual.esTesoro()){
                explorador.registrarTesoro(sectorActual.getValor());
                tesorosAlcanzables++;
            }else if(sectorActual.esTrampa()){
                explorador.registrarTrampa(sectorActual.getValor());
            }
            //casos recursivos, arriba, abajo, izquierda, derecha
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila-1, columna, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila+1, columna, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila, columna-1, contadorVisitadas);
            tesorosAlcanzables += explorarDesde(ciudad, explorador, visitadas, fila, columna+1, contadorVisitadas);
        }
        return tesorosAlcanzables;
        //throw new UnsupportedOperationException("TODO explorarDesde");
    }



}