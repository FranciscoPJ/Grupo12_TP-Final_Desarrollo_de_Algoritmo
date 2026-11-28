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

    private void setcambiarPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    // metodos propios
    public void cambiarPosicion(int fila, int columna) {
        setcambiarPosicion(fila, columna);
    }

    // le agregue setter por buenas practicas de programacion
    public void registrarTesoro(int recompensa) {
        // TO DO: incrementar contador y puntaje.

        /*
         * Fijate en las dos primeras operaciones con tesorosRec. El getter lee el total
         * y la suma actualiza tu variable local. Recién al ejecutar
         * setTesorosRecolectados(tesorosRec) se guarda ese nuevo total en el
         * explorador.
         */

        int tesorosRec = getTesorosRecolectados();
        tesorosRec = tesorosRec + 1;
        setTesorosRecolectados(tesorosRec);

        int puntajeActual = getPuntaje();
        puntajeActual = puntajeActual + recompensa;
        setPuntaje(puntajeActual);

        // consulta 8 si es posible
        // comente lo de abajo
        // throw new UnsupportedOperationException("TO DO registrarTesoro");
    }

    /*
     * Por ejemplo, si el explorador tenía 0 trampas y 10 puntos, después de
     * registrarTrampa(4) queda con 1 trampa y 6 puntos.
     */
    public void registrarTrampa(int penalizacion) {
        // TO DO: incrementar contador y descontar puntaje.
        // throw new UnsupportedOperationException("TO DO registrarTrampa");
        int trampas = getTrampasEncontradas();
        trampas = trampas + 1;
        setTrampasEncontradas(trampas);

        int puntajeActual = getPuntaje();
        puntajeActual = puntajeActual - penalizacion;
        setPuntaje(puntajeActual);
    }

    public void reiniciarResultados() {
        // TO DO: poner contadores y puntaje en cero.
        // throw new UnsupportedOperationException("TO DO reiniciarResultados");

        // con los setters setero todo a cero
        setTesorosRecolectados(0);
        setTrampasEncontradas(0);
        setPuntaje(0);
    }
}
