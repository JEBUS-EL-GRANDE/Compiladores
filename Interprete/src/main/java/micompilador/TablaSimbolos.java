package micompilador;

public class TablaSimbolos {
    public static final int MAX = 50;

    private TipoID V[];
    private int n;

    public TablaSimbolos() {
        this.V = new TipoID[MAX + 1];
        this.n = -1;
    }

    public int instalar(String ac, double valor) {

        if (n > MAX) {
            throw new ArrayIndexOutOfBoundsException("Tabla de símbolos llena");
        }
        n++;
        V[n] = new TipoID(ac, valor);
        return n;
    }
    public String getNombre(int pos) {
        return V[pos].getNombre();
    }

    public int existe(String ac) {
        int pos = 0;
        boolean encontrado = false;

        while ((pos <= n) && (!encontrado)) {
            if (V[pos].getNombre().equalsIgnoreCase(ac)) {
                return pos;
            }
            pos++;
        }
        if (encontrado) {
            return pos;
        } else {
            return -1;
        }
    }

    public double getValor(int pos) {
        if (pos > n) {
            throw new ArrayIndexOutOfBoundsException("getValor:Posición no existe");
        }
        return V[pos].getValor();
    }

    public void setValor(int pos, double valor) {
        if (pos > n) {
            throw new ArrayIndexOutOfBoundsException("getValor:Posición no existe");
        }
        V[pos].setValor(valor);
    }

}
