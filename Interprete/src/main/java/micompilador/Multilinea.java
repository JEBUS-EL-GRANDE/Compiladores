
// java
package micompilador;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Multilinea {
    public static final int MAXLINEAS = 100;
    public static final int MAXLONG = 500;
    final int EOLN = '\n'; // Caracter marcador de fin de linea
    final int EOF = '\0';
    // Primera dimensión = filas, segunda = columnas (longitud de linea)
    private char[][] A = new char[MAXLINEAS + 2][MAXLONG + 2];
    private int fila = 0; // Fila y Columna corriente del "cabezal"
    private int col = 0;
    private int cantLineas; // Guarda la cantidad de lineas que tiene el SELF.

    public Multilinea(File file) {
        if (file == null) {
            JOptionPane.showMessageDialog(null, "Por favor, seleccione un archivo.");
            return;
        }
        fila = 0;
        col = 0;
        try (FileReader lector = new FileReader(file)) {
            int caracter;
            // usar A.length y A[fila].length para evitar desbordamientos
            while (((caracter = lector.read()) != -1) && (fila < A.length)) {
                // primer caracter de la fila en la columna 0
                A[fila][col] = (char) caracter;
                col = 1;
                while (((caracter = lector.read()) != -1) && (caracter != EOLN)) {
                    if (col < A[fila].length - 1) { // dejar espacio para '\0' y EOLN
                        A[fila][col] = (char) caracter;
                        col++;
                    }
                }
                // Poner fin al string A[Fila] de forma segura
                if (col < A[fila].length) {
                    A[fila][col] = '\0';
                } else {
                    A[fila][A[fila].length - 1] = '\0';
                }
                if (col + 1 < A[fila].length) {
                    A[fila][col + 1] = EOLN;
                } else {
                    A[fila][A[fila].length - 1] = EOLN;
                }
                fila++;
                col = 0;
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo: " + e.getMessage());
        }
        cantLineas = fila; // CantLineas es un campo private de la Class.
        fila = col = 0; // Situar el cabezal.
    }

    public final boolean fin() {
        // verdadero cuando el cabezal ya está más allá o igual al número de líneas leídas
        return (fila >= cantLineas);
    }

    public final char cc() {
        if (fin()) {
            return EOF; // Fin de archivo. Devolver EOF
        }
        char c = A[fila][col];
        if (c == '\0') {
            return EOLN; // Fin de linea. Devolver EOLN
        }
        return c;
    }

    public final void avanzar() {
        if (fin()) { // Diverge
            System.out.print("\n");
            System.out.print("Multilinea::Avanzar :  No se puede avanzar, pues el cabezal esta situado en el final.");
            System.exit(1);
        }
        if (A[fila][col] == '\0') { // Estamos parados en el final de una linea :
            fila++;
            col = 0;
        } else { // Avanzar en la misma fila
            col++;
            // evitar avanzar fuera de la fila
            if (col >= A[fila].length) {
                System.out.print("\n");
                System.out.print("Multilinea::Avanzar: se intento avanzar fuera de la linea.");
                System.exit(1);
            }
        }
    }

    public final void Posicionar(int fila, int col) {
        if ((1 <= fila) && (fila <= CantFilas()) && (1 <= col) && (col <= CantCars(fila))) {
            this.fila = fila - 1;
            this.col = col - 1;
        } else { // diverge
            System.out.print("\n\nMultilinea::Posicionar:\n");
            System.out.print("   La coordenada matricial (");
            System.out.print(fila);
            System.out.print(", ");
            System.out.print(col);
            System.out.print(") no existe en el multilinea.\n");
            System.out.print("   Por favor, verifique su existencia con las operaciones CantFilas( ) y \n");
            System.out.print("   CantCars( int ). ");
            System.exit(1);
        }
    }

    public final int getFila() {
        return fila + 1;
    }

    public final int getCol() {
        return col + 1;
    }

    public final int CantFilas() {
        return cantLineas;
    }

    public final int CantCars(int f) {
        if ((1 <= f) && (f <= CantFilas())) {
            int contador = 0;
            int k = 0;
            // proteger con el limite de la fila
            while (k < A[f - 1].length && A[f - 1][k] != EOLN) {
                contador++;
                k++;
            }
            return contador; // El EOLN no es contado en este retorno (longitud útil)
        } else { // Diverge
            System.out.print("\n");
            System.out.print("Multilinea::CantCars: el numero de fila especificado no es correcto.");
            System.exit(1);
            return 0;
        }
    }

    public final String Linea(int f) {
        if ((1 <= f) && (f <= CantFilas())) {
            int len = 0;
            while (len < A[f - 1].length && A[f - 1][len] != EOLN) {
                len++;
            }
            return new String(A[f - 1], 0, len);
        } else { // Diverge
            System.out.print("\n");
            System.out.print("Multilinea::Linea: el numero de fila especificado no es correcto.");
            System.exit(1);
            return "";
        }
    }

    @Override
    public String toString() {
        StringBuilder cad = new StringBuilder();
        for (int i = 0; i < cantLineas; i++) {
            int k = 0;
            while (k < A[i].length && A[i][k] != EOLN) {
                cad.append(A[i][k]);
                k++;
            }
            cad.append((char) EOLN);
        }
        return cad.toString();
    }
}