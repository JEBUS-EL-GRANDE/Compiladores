package micompilador;

public class RegistroPR {

    private String nombre;
    private Token T;

    public RegistroPR(String nombre, Token t) {
        this.nombre = nombre;
        T = t;
    }

    public String getNombre() {
        return nombre;
    }

    public Token getToken() {
        return T;
    }
}
