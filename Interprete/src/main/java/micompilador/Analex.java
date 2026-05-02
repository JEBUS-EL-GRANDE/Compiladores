package micompilador;
import java.io.File;
public class Analex {
    public static final int ERROR_LEXICO = 100;
    private Multilinea M;
    private Token T;
    public TablaSimbolos TS;
    private TablaPrivada TP;
    private String lexema;
    public Analex(File file) {
        M = new Multilinea(file);
        T = new Token();
        TS = new TablaSimbolos();
        TP = new TablaPrivada();
        lexema = "";
    }
    public void avanzar() {
        T = new Token();
        String ac = "";
        int estado = 0;
        while (true) {
            char c = M.cc();

            switch (estado) {

                case 0:
                    if ((c == ' ') || (c == M.EOLN) || (c == '\r')) {
                        M.avanzar();
                        estado = 0;
                    } else if (Character.isLetter(c)) {
                        ac += c;
                        estado = 1;
                        M.avanzar();
                    } else if (Character.isDigit(c)) {
                        ac += c;
                        estado = 3;
                        M.avanzar();
                        // AÑADIENDON ("HOLA MUNOD")
                    } else if (c == '(') {
                        T.setTokenID(IdentificadoresToken.PA); // Paréntesis abierto
                        M.avanzar();
                        return;
                    } else if (c == ')') {
                        T.setTokenID(IdentificadoresToken.PC); // Paréntesis cerrado
                        M.avanzar();
                        return;
                        // para la asignacion
                    } else if (c == ':') { // Detectar :=
                        M.avanzar();
                        if (M.cc() == '=') { // Verifica que venga '='
                            M.avanzar();
                            T.setTokenID(IdentificadoresToken.ASIGNACION);
                            return;
                        } else {
                            T.setTokenID(IdentificadoresToken.DOSPUNTOS); // solo :
                            return;
                        }
                    } else if (c == '"') { // Detectar literales
                        ac = "";
                        M.avanzar(); // saltar primera comilla
                        while (M.cc() != '"' && M.cc() != M.EOF) {
                            ac += M.cc();
                            M.avanzar();
                        }
                        M.avanzar(); // saltar comilla final
                        T.setTokenID(IdentificadoresToken.LITERAL);
                        T.setLexema(ac); // Guardamos el string literal
                        return;
                        //
                    } else if (c == ',') {
                        T.setTokenID(IdentificadoresToken.COMA);
                        M.avanzar();
                        return;
                    } else if (c == '+') {
                        T.setTokenID(IdentificadoresToken.SUMA);
                        M.avanzar();
                        return;
                    } else if (c == '-') {
                        T.setTokenID(IdentificadoresToken.RESTA);
                        M.avanzar();
                        return;
                    } else if (c == '*') {
                        T.setTokenID(IdentificadoresToken.POR);
                        M.avanzar();
                        return;
                    } else if (c == '/') {
                        T.setTokenID(IdentificadoresToken.DIV);
                        M.avanzar();
                        return;
                    } else if (c == '=') {
                        T.setTokenID(IdentificadoresToken.IGUAL); // O ASIGNACION según tu definición
                        M.avanzar();
                        return;

                    } else if (c == '>' || c == '<') {

                        char operador = c; // '>' o '<'
                        M.avanzar(); // mirar el siguiente caracter
                        char sig = M.cc();

                        if (sig == '=') { // >= o <=
                            M.avanzar(); // consumir '='

                            if (operador == '>') {
                                T.setTokenID(IdentificadoresToken.MAYORI); // >=
                            } else {
                                T.setTokenID(IdentificadoresToken.MENORI); // <=
                            }

                        } else {
                            // solo '>' o '<'
                            if (operador == '>') {
                                T.setTokenID(IdentificadoresToken.MAYOR); // >
                            } else {
                                T.setTokenID(IdentificadoresToken.MENOR); // <
                            }
                        }

                        return;
                    }

                    else if (c == M.EOF) {
                        estado = 7;
                    } else {
                        estado = 8;
                    }
                    break;

                case 1:
                    if (Character.isLetter(c)) {
                        ac += c;
                        M.avanzar();
                        estado = 1;
                    } else if (Character.isDigit(c)) {
                        ac += c;
                        M.avanzar();
                        estado = 1;
                    } else if (c == '_') {
                        ac += '_';
                        M.avanzar();
                        estado = 1;
                    } else {
                        estado = 2;
                    }
                    break;

                case 2: {
                    int pos = TP.existe(ac);
                    if (pos != -1) {
                        T.setTokenID(TP.getToken(pos).getTokenID());
                        return;
                    } else {
                        pos = TS.existe(ac);
                        if (pos != -1) {
                            T.setTokenID(IdentificadoresToken.ID);
                            T.setAtr(pos);
                            return;
                        } else {
                            pos = TS.instalar(ac, 0);
                            T.setTokenID(IdentificadoresToken.ID);
                            T.setAtr(pos);
                            return;
                        }
                    }
                }

                case 3: {
                    if (Character.isDigit(c)) {
                        ac += c;
                        M.avanzar();
                        estado = 3;
                    } else if (c == '.') {
                        ac += '.';
                        M.avanzar();
                        estado = 4;
                    } else {
                        estado = 6;
                    }
                    break;
                }

                case 4: {
                    if (Character.isDigit(c)) {
                        ac += c;
                        M.avanzar();
                        estado = 5;
                    } else {
                        estado = 8;
                    }
                    break;
                }

                case 5: {
                    if (Character.isDigit(c)) {
                        ac += c;
                        M.avanzar();
                        estado = 5;
                    } else {
                        estado = 6;
                    }
                    break;
                }

                case 6: {
                    double val = Double.parseDouble(ac);
                    T.setTokenID(IdentificadoresToken.NUM);
                    T.setAtr(val);
                    return;
                }

                case 7: {
                    T.setTokenID(IdentificadoresToken.FIN);
                    return;
                }

                case 8: {
                    T.setTokenID(IdentificadoresToken.ERROR);
                    T.setAtr(ERROR_LEXICO);
                    return;
                }
            }
        }
    }

    public Token getToken() {
        return T;
    }

    public int getFila() {
        return M.getFila();
    }

    public int getCol() {
        return M.getCol();
    }

    public void posicionar(int fila, int col) {
        M.Posicionar(fila, col);
    }
}
