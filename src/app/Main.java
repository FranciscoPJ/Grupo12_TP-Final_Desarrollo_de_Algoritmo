package app;
import modelo.*;
import datos.DatosIniciales;
import algoritmos.*;

import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Ciudad ciudad=crearCiudad();
        Explorador[] exploradores=crearExploradores();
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
                    //Ejemplo de llamada, podria cambiar
                    System.out.println("Tesoros: ".explorar(ciudad,explorador,1).getTesorosRecuperados());
                    break;
                case 4 : 
                    //COMPLETAR
                    break;
                
                case 0 : System.out.println("Fin");
                break;
                default: System.out.println("Opción inválida");
            }
        }while(opcion!=0);
    }



    public static Ciudad crearCiudad(){
        /* COMPLETAR */
    }

    public static Explorador[] crearExploradores(){
        //COMPLETAR 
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


    public static Expedicion explorar(Ciudad ciudad,Explorador explorador,int idExpedicion){
            // TODO: crear boolean[][] visitadas, medir con System.nanoTime(),
            // llamar al auxiliar recursivo y construir Expedicion.
            throw new UnsupportedOperationException("TODO explorar");
    }
    /** El auxiliar debe incluir casos base y cuatro llamadas recursivas. */
    private static int explorarDesde(Ciudad ciudad,Explorador explorador,boolean[][] visitadas,int fila,int columna,int[] contadorVisitadas){
        // TODO: contar tesoros, registrar trampas y contar celdas visitadas.
        throw new UnsupportedOperationException("TODO explorarDesde");
    }



}