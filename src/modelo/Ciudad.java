package modelo;

public class Ciudad {
    private Sector[][] sectores;

    public Ciudad(int filas, int columnas) {
        if (filas <= 0 || columnas <= 0)
            throw new IllegalArgumentException("Dimensiones inválidas");

        this.sectores = new Sector[filas][columnas];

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

    public boolean posicionValida(int fila, int columna) {
        boolean valida = false;
        if ((fila >= 0 && fila < getFilas()) && (columna >= 0 && columna < getColumnas())) {
            valida = true;
        }
        return valida;
    }

    public Sector getSector(int fila, int columna) {
        if (!posicionValida(fila, columna))
            throw new IndexOutOfBoundsException();
        return sectores[fila][columna];
    }

    public void modificar(int fila, int columna, Sector sector) {
        if (!posicionValida(fila, columna))
            throw new IndexOutOfBoundsException();
        this.sectores[fila][columna] = sector;
    }

    public boolean esTransitable(int fila, int columna) {
        boolean transitable = false;
        if (posicionValida(fila, columna) && this.sectores[fila][columna] != null) {
            transitable = true;
        }
        return transitable;
    }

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

    /**
     * En caso de empate devolver el índice menor; si no hay tesoros, devolver 0.
     */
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

    public Ciudad clonar() {
        Ciudad copia = new Ciudad(getFilas(), getColumnas());
        for (int i = 0; i < getFilas(); i++) {
            for (int j = 0; j < getColumnas(); j++) {
                copia.modificar(i, j, this.sectores[i][j]);
            }
        }
        return copia;
    }

    public void informeGeneral() {
    }
}
