package modelo;

public class Explorador {
    // Completar atributos
    private final int id;
    private final String nombre;
    private int fila, columna, tesorosRecolectados, trampasEncontradas, puntaje;

    public Explorador(int id, String nombre, int fila, int columna) {
        this.id = id;
        this.nombre = nombre;
        this.fila = fila;
        this.columna = columna;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public int getTesorosRecolectados() {
        return tesorosRecolectados;
    }

    public int getTrampasEncontradas() {
        return trampasEncontradas;
    }

    public int getPuntaje() {
        return puntaje;
    }

    // setters
    private void setTesorosRecolectados(int tesorosRecolectados) {
        this.tesorosRecolectados = tesorosRecolectados;
    }

    private void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    private void setTrampasEncontradas(int trampasEncontradas) {
        this.trampasEncontradas = trampasEncontradas;
    }

    // A partir de aca, son metodos propios ----------------------

    // Permite actualizar la posición del explorador desde otra clase
    public void cambiarPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    // Incrementa en uno el contador de tesoros y 
    // suma la recompensa al puntaje acumulado
    public void registrarTesoro(int recompensa) {
        if (recompensa <= 0) {
            throw new UnsupportedOperationException("TO DO registrarTesoro");
        }

        int tesorosRec = getTesorosRecolectados();
        tesorosRec = tesorosRec + 1;
        setTesorosRecolectados(tesorosRec);

        int puntajeActual = getPuntaje();
        puntajeActual = puntajeActual + recompensa;
        setPuntaje(puntajeActual);

    }

    // Incrementa en uno el contador de trampas y 
    // resta la penalización al puntaje acumulado
    public void registrarTrampa(int penalizacion) {
        if (penalizacion <= 0) {
            throw new UnsupportedOperationException("TO DO registrarTrampa");
        }

        int trampas = getTrampasEncontradas();
        trampas = trampas + 1;
        setTrampasEncontradas(trampas);

        int puntajeActual = getPuntaje();
        puntajeActual = puntajeActual - penalizacion;
        setPuntaje(puntajeActual);
    }

    // Setea los contadores y el puntaje en cero
    public void reiniciarResultados() {

        setTesorosRecolectados(0);
        setTrampasEncontradas(0);
        setPuntaje(0);

        if (getTesorosRecolectados() != 0
                || getTrampasEncontradas() != 0
                || getPuntaje() != 0) {

            throw new UnsupportedOperationException("TO DO reiniciarResultados");
        }
    }
}
