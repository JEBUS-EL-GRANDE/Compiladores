package micompilador;

public class TipoID {
    private String nombre;
    private double valor;

    public TipoID(String nombre, double valor) {
        this.nombre = nombre;
        this.valor = valor;
    }
    public TipoID(){
        this("",0.0);
    }

    public String getNombre() {
        return nombre;
    }

    public double getValor() {
        return valor;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
