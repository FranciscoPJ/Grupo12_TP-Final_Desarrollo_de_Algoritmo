package modelo;

/** null en la matriz significa muro; un Sector nunca es muro. */
public class Sector {
    public static final int INICIO = 0, LIBRE = 1, TESORO = 2, TRAMPA = 3; // final significa que es una constante
    private int tipo;
    private int valor; // Recompensa positiva del tesoro o penalización positiva de la trampa.

    public Sector(int tip, int val) {
        this.tipo = tip;
        this.valor = val;
    }

    // getters
    public int getTipo() {
        return this.tipo;
    }

    public int getValor() {
        return this.valor;
    }

    // setters
    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getEmoji() {
        // Devuelve un simbolo para cada sector. Ver donde lo pueden utilizar

        String simbolo = (getTipo() == 0) ? "🚩"
                : (getTipo() == 1) ? "⬜" : (getTipo() == 2) ? "💎" : "💣";
        return simbolo;
    }

    // true si es tesoro, false caso contrario
    public boolean esTesoro() {
        return this.tipo == TESORO;
    }

    // true si es trampa, false caso contrario
    public boolean esTrampa() {
        return this.tipo == TRAMPA;
    }
}