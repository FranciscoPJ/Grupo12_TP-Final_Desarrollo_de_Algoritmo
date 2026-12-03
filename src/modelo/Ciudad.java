package modelo;

import java.util.Random;

public class Ciudad {
    private Sector[][] sectores;
    private String ultimoInforme;

    public Ciudad(int filas, int columnas) {
        if (filas <= 0 || columnas <= 0)
            throw new IllegalArgumentException("Dimensiones inválidas");

        this.sectores = new Sector[filas][columnas];
        this.ultimoInforme = "";

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                this.sectores[i][j] = new Sector(Sector.LIBRE, 0);
            }
        }
    }

    public int getFilas() {
        return this.sectores.length;
    }

    public int getColumnas() {
        return this.sectores[0].length;
    }

    public String getUltimoInforme() {
        return this.ultimoInforme;
    }

    private void setUltimoInforme(String inf) {
        this.ultimoInforme = inf;
    }

    // Comprueba las coordenadas esten dentro de los limites de la matriz
    public boolean posicionValida(int fila, int columna) {
        boolean valida = false;
        if ((fila >= 0 && fila < getFilas()) && (columna >= 0 && columna < getColumnas())) {
            valida = true;
        }
        return valida;
    }

    // Recibe las coordenadas y devuelve el Sector almacenado en esa posicion
    public Sector getSector(int fila, int columna) {
        if (!posicionValida(fila, columna))
            throw new IndexOutOfBoundsException();
        return sectores[fila][columna];
    }

    // Permite modificar el contenido de una celda
    public void modificar(int fila, int columna, Sector sector) {
        if (!posicionValida(fila, columna))
            throw new IndexOutOfBoundsException();
        this.sectores[fila][columna] = sector;
    }

    // Verifica dos condiciones:
    // que la posicion exista
    // que no sea un muro
    public boolean esTransitable(int fila, int columna) {
        boolean transitable = false;
        if (posicionValida(fila, columna) && this.sectores[fila][columna] != null) {
            transitable = true;
        }
        return transitable;
    }
    
    // Devuelve la cantidad total de tesoros
    public int contarTesoros() {
        int total = 0;
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTesoro()) {
                    total++;
                }
            }
        }
        return total;
    }

    // Devuelve la cantidad total de trampas
    public int contarTrampas() {
        int total = 0;
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTrampa()) {
                    total++;
                }
            }
        }
        return total;
    }

    // Devuelve la cantidad total de caminos libres
    public int contarTransitables() {
        int total = 0;
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null) {
                    total++;
                }
            }
        }
        return total;
    }
    
    // Devuelve un arreglo con la cantidad de tesoros de cada columna.
    public int[] tesorosPorFila() {
        int[] tesFil = new int[getFilas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTesoro()) {
                    tesFil[i]++;
                }
            }
        }
        return tesFil;
    }

    // Devuelve un arreglo con la cantidad de tesoros de cada columna.
    public int[] tesorosPorColumna() {
        int[] tesCol = new int[getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTesoro()) {
                    tesCol[j]++;
                }
            }
        }
        return tesCol;
    }

    // Devuelve un arreglo con la cantidad de trampas de cada fila.
    public int[] trampasPorFila() {
        int[] tramFil = new int[getFilas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTrampa()) {
                    tramFil[i]++;
                }
            }
        }
        return tramFil;
    }

    // Devuelve un arreglo con la cantidad de trampas de cada columna.
    public int[] trampasPorColumna() {
        int[] tramCol = new int[getColumnas()];
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] != null && this.sectores[i][j].esTrampa()) {
                    tramCol[j]++;
                }
            }
        }
        return tramCol;
    }

    // Devuelve un indice de fila con la cantidad de tesoros mas alto de las filas.
    public int filaConMasTesoros() {
        int[] tesorosPorFila = tesorosPorFila();
        int mayor = 0;
        for (int i = 0; i < getFilas(); i++) {
            if (tesorosPorFila[i] > tesorosPorFila[mayor]) {
                mayor = i;
            }
        }
        return mayor;
    }

    // Devuelve un indice de columna con la cantidad de tesoros mas alto de las columnas.
    public int columnaConMasTesoros() {
        int[] tesorosPorColumna = tesorosPorColumna();
        int mayor = 0;
        for (int i = 0; i < getColumnas(); i++) {
            if (tesorosPorColumna[i] > tesorosPorColumna[mayor]) {
                mayor = i;
            }
        }
        return mayor;
    }

    // muestra el mapa
    public void mostrarMapa() {
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                if (this.sectores[i][j] == null) {
                    System.out.print("⬛");
                } else {
                    System.out.print(this.sectores[i][j].getEmoji());
                }
            }
            System.out.println();
        }
    }

    // Crea otra ciudad con las mismas dimensiones y 
    // copia las referencias a los sectores de la matriz original.
    public Ciudad clonar() {
        Ciudad copia = new Ciudad(getFilas(), getColumnas());
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                Sector s = this.sectores[i][j];
                if(s == null){
                    copia.modificar(i, j, null);
                }else{
                    copia.modificar(i, j, new Sector(s.getTipo(), s.getValor()));
                }
                
            }
        }
        return copia;
    }

    // Construye una cadena de String con las dimensiones, 
    // cantidades de tesoros y trampas, celdas transitables y 
    // filas y columnas con más tesoros.
    public void informeGeneral() {

        int[] tesorosFila = tesorosPorFila();
        int[] trampasFila = trampasPorFila();
        int[] tesorosColumna = tesorosPorColumna();
        int[] trampasColumna = trampasPorColumna();

        String texto = "\n";

        texto = texto + "Dimensiones: " + getFilas()
                + " filas x " + getColumnas() + " columnas\n";

        texto = texto + "\nDetalle por fila\n";

        for (int fil = 0; fil < tesorosFila.length; fil++) {

            texto = texto + "Fila " + fil;

            if (fil < 10) {
                texto = texto + " ";
            }

            texto = texto + " | Tesoros: " + tesorosFila[fil]
                    + " | Trampas: " + trampasFila[fil] + "\n";
        }

        texto = texto + "\nDetalle por columna\n";

        for (int col = 0; col < tesorosColumna.length; col++) {

            texto = texto + "Columna " + col;

            if (col < 10) {
                texto = texto + " ";
            }

            texto = texto + " | Tesoros: " + tesorosColumna[col]
                    + " | Trampas: " + trampasColumna[col] + "\n";
        }

        texto = texto + "\nResumen de la ciudad\n";

        texto = texto + "Total de tesoros: "
                + contarTesoros() + "\n";

        texto = texto + "Total de trampas: "
                + contarTrampas() + "\n";

        texto = texto + "Celdas transitables: "
                + contarTransitables() + "\n";

        texto = texto + "Fila con más tesoros es la número: "
                + filaConMasTesoros() + "\n";

        texto = texto + "Columna con más tesoros es la número: "
                + columnaConMasTesoros() + "\n";

        setUltimoInforme(texto);

    }

    // Recibe las dimensiones, los porcentajes ingresados 
    // por el usuario y la cantidad deseada de puntos de inicio.
    public static Ciudad crearCiudadPersonalizada(int filas, int columnas, int tesoros, int trampas, int muros, int cantInicios) {

        Ciudad ciudad = new Ciudad(filas, columnas);
        Random random = new Random();

        // Genera aleatoriamente el contenido de cada celda.
        for (int fil = 0; fil < filas; fil++) {
            for (int col = 0; col < columnas; col++) {

                int sorteo = random.nextInt(100);
                Sector sector;

                if (sorteo < tesoros) {
                    sector = new Sector(Sector.TESORO, 10);

                } else if (sorteo < tesoros + trampas) {
                    sector = new Sector(Sector.TRAMPA, 4);

                } else if (sorteo < tesoros + trampas + muros) {
                    sector = null;

                } else {
                    sector = new Sector(Sector.LIBRE, 0);
                }

                ciudad.modificar(fil, col, sector);
            }
        }

        // Coloca aleatoriamente los puntos de inicio.
        int iniciosColocados = 0;
        int cantidadInicios = cantInicios;

        if (ciudad.contarTransitables() < cantidadInicios) {
            cantidadInicios = ciudad.contarTransitables();
        }

        while (iniciosColocados < cantidadInicios) {

            int fil = random.nextInt(filas);
            int col = random.nextInt(columnas);

            Sector actual = ciudad.getSector(fil, col);

            if (actual != null && actual.getTipo() != Sector.INICIO) {

                ciudad.modificar(fil, col, new Sector(Sector.INICIO, 0));

                iniciosColocados++;
            }
        }

        return ciudad;
    }

    // case 7 parte 2
    // Sortea el contenido de cada celda
    public static Ciudad crearCiudadAleatoria(int filas, int columnas, int cantidadInicios, Random random) {
        Ciudad ciudad = new Ciudad(filas, columnas);
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int sorteo = random.nextInt(100);
                Sector sector;

                if (sorteo < 26) {
                    sector = null;
                } else if (sorteo < 28) {
                    sector = new Sector(Sector.TESORO, 10);
                } else if (sorteo < 30) {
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
    public static void ubicarExploradores(Ciudad ciudad, Explorador[] exploradores) {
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
}
