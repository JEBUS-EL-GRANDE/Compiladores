package micompilador;
import javax.swing.*;
import java.io.File;
import static micompilador.IdentificadoresToken.*;
public class Interprete {
    private double operando1;
    private double operando2;
    private char operador;
     private double resultado;
    private boolean tipoExprBinaria;
    File arch;
    Analex A;
    public Interprete() {
        arch = new File("src/main/java/micompilador/miprog.329");
                //"C:\\Users\\HP\\IdeaProjects\\Interprete_(1)\\Interprete\\Interprete\\src\\main\\java\\micompilador\\miprog.329");
        A = new Analex(arch);
        A.avanzar();
    }
    private boolean esSentencia(Token T) {
        switch (T.getTokenID()) {
            case ID: return true;
            case IMPRIMIR: return true;
            case ENTRADA: return true;
            case MIENTRAS: return true;
            case SI: return true;
            default: return false;
        }
    }
    public void lectura() {
        A.avanzar();
        Token T = A.getToken();
        if (T.getTokenID() == PA) {
            A.avanzar();
            T = A.getToken();
            if (T.getTokenID() == ID) {
                double val = Double.parseDouble(JOptionPane.showInputDialog("Ingrese valor"));
                A.TS.setValor((int) T.getAtr(), val);
                A.avanzar();
                T = A.getToken();
                if (T.getTokenID() == PC) {
                    A.avanzar();
                } else {
                    throw new RuntimeException("Error: Se esperaba paréntesis que cierra");
                }
            } else {
                throw new RuntimeException("Error: Se esperaba un identificador");
            }
        } else {
            throw new RuntimeException("Error: Se esperaba paréntesis abierto");
        }
    }

    private void operando(int k) {
        Token T = A.getToken();
        if (T.getTokenID() == ID) {
            if (k == 1) {
                operando1 = A.TS.getValor((int) T.getAtr());
            } else {
                operando2 = A.TS.getValor((int) T.getAtr());
            }
            A.avanzar();
        } else if (T.getTokenID() == NUM) {
            if (k == 1) {
                operando1 = T.getAtr();
            } else {
                operando2 = T.getAtr();
            }
            A.avanzar();
        } else if (T.getTokenID() == PA) {
            A.avanzar();
            double val = expr();
            if (k == 1) {
                operando1 = val;
            } else {
                operando2 = val;
            }
            Token T2 = A.getToken();
            if (T2.getTokenID() == PC) {
                A.avanzar();
            } else {
                throw new RuntimeException("Error: Se esperaba paréntesis que cierra");
            }
        } else {
            System.out.println("Error: Se esperaba Identificador, Número o Paréntesis");
            System.out.println("Token actual: " + T);
            System.exit(1   );
        }
    }
    private void operador() {
        Token T = A.getToken();
        switch (T.getTokenID()) {
            case SUMA:
                operador = '+';
                break;
            case RESTA:
                operador = '-';
                break;
            case POR:
                operador = '*';
                break;
            case DIV:
                operador = '/';
                break;
            default:
                System.out.println("Error: Se esperaba operador aritmético");
                System.exit(1);
        }
        A.avanzar();
    }
    private void expr1() {
        Token T = A.getToken();
        if ((T.getTokenID() == SUMA) || (T.getTokenID() == RESTA) || (T.getTokenID() == POR)
                || (T.getTokenID() == DIV)) {
            operador();
            operando(2);
            tipoExprBinaria = true;
        } else {
            tipoExprBinaria = false;
        }
    }
    private double expr() {
        operando(1);
        expr1();
        if (tipoExprBinaria) {
            switch (operador) {
                case '+':
                resultado = operando1 + operando2;
                return resultado;
                case '-':
                resultado = operando1 - operando2;
                return resultado;
                case '*':
                resultado = operando1 * operando2;
                return resultado;
                case '/':
                if (operando2 != 0) {
                    resultado = operando1 + operando2;
                    return resultado;
                } else {
                    throw new ArithmeticException("División por cero");
                }
            }
        }
        resultado = operando1;
        return resultado;
    }

    public void asignacion() {//Id := Expr
        Token T = A.getToken();
        A.avanzar();
        Token T2 = A.getToken();
        if (T2.getTokenID() == ASIGNACION) {
            A.avanzar();
            double res = expr();
            A.TS.setValor((int) T.getAtr(), res);
        } else {
            throw new RuntimeException("Error: Se esperaba un operador de asignación");
        }
    }

    public boolean condicion() {
        double val1 = expr();
        Token T = A.getToken();
        IdentificadoresToken op = T.getTokenID();
        A.avanzar();
        double val2 = expr();

        switch (op) {
            case MAYOR:
                return val1 > val2;
            case MENOR:
                return val1 < val2;
            case MAYORI:
                return val1 >= val2;
            case MENORI:
                return val1 <= val2;
            case IGUAL:
                return val1 == val2;
            default:
                throw new RuntimeException("Error: Se esperaba operador relacional");
        }
    }
    //------------------------------------------------------
    public void impresion() {
        A.avanzar();
        Token T = A.getToken();
        boolean tieneParentesis = false;
        if (T.getTokenID() == PA) {
            tieneParentesis = true;
            A.avanzar();
            T = A.getToken();
        }
        while (true) {
            if (T.getTokenID() == LITERAL) {
                System.out.print(T.getLexema());
                A.avanzar();
            } else {
                System.out.print(expr());
            }

            T = A.getToken();
            if (T.getTokenID() == COMA) {
                A.avanzar();
                T = A.getToken();
            } else {
                break;
            }
        }

        if (tieneParentesis) {
            if (T.getTokenID() == PC) {
                A.avanzar();
            }
        }
        System.out.println();
    }
    //------------------------------------------------------
    public void mientras() {
        int filaInicio = A.getFila();
        int colInicio = A.getCol();
        A.avanzar();
        boolean cond = condicion();
        if (cond) {
            while (cond) {
                Token T = A.getToken();
                while (T.getTokenID() != FINM && T.getTokenID() != FIN) {
                    sentencia();
                    T = A.getToken();
                }
                A.posicionar(filaInicio, colInicio);
                A.avanzar(); // Leer el primer token de la condición de nuevo
                cond = condicion();
            }
        }
        Token T = A.getToken();
        int depth = 0;
        while (true) {
            if (T.getTokenID() == MIENTRAS) {
                depth++;
            } else if (T.getTokenID() == FINM) {
                if (depth == 0) {
                    break;
                }
                depth--;
            } else if (T.getTokenID() == FIN) {
                break; // Error o fin de archivo
            }
            A.avanzar();
            T = A.getToken();
        }
        A.avanzar();
    }
    //-------------------------------------------------------------
    public void condicional() {//si
        A.avanzar();
        boolean res = condicion();
        if (res) {
            sentencia();
        } else {
            saltarSentencia();
        }
    }
    private void saltarSentencia() {
        Token T = A.getToken();
        switch (T.getTokenID()) {
            case ID: saltarAsignacion();
                break;
            case IMPRIMIR: saltarImpresion();
                break;
            case ENTRADA: saltarLectura();
                break;
            case MIENTRAS: saltarMientras();
                break;
            case SI: saltarCondicional();
                break;
            case FINM:// Si encontramos FINM esperando una sentencia, es un error o fin de bloque
                break;// Pero en saltarSentencia, simplemente no hacemos nada
            default:
                break;
        }
    }
    private void saltarAsignacion() {// ID := Expr
        A.avanzar();
        Token T = A.getToken();
        if (T.getTokenID() == ASIGNACION) {
            A.avanzar();
            saltarExpr();
        }
    }
    private void saltarImpresion() {
        A.avanzar();
        Token T = A.getToken();
        boolean tieneParentesis = false;
        if (T.getTokenID() == PA) {
            tieneParentesis = true;
            A.avanzar();
            T = A.getToken();
        }
        while (true) {
            if (T.getTokenID() == LITERAL) {
                A.avanzar();
            } else {
                saltarExpr();
            }
            T = A.getToken();
            if (T.getTokenID() == COMA) {
                A.avanzar();
                T = A.getToken();
            } else {
                break;
            }
        }
        if (tieneParentesis) {
            if (T.getTokenID() == PC) {
                A.avanzar();
            }
        }
    }
    private void saltarLectura() {
        A.avanzar(); // ENTRADA
        if (A.getToken().getTokenID() == PA) {
            A.avanzar();
            if (A.getToken().getTokenID() == ID) {
                A.avanzar();
                if (A.getToken().getTokenID() == PC) {
                    A.avanzar();
                }
            }
        }
    }
    private void saltarMientras() {// Saltar condicion
        A.avanzar();
        saltarCondicion();
        int depth = 0;// Saltar cuerpo (bloque hasta FINM
        Token T = A.getToken();
        while (true) {
            if (T.getTokenID() == MIENTRAS) {
                depth++;
            } else if (T.getTokenID() == FINM) {
                if (depth == 0) {
                    break;
                }
                depth--;
            } else if (T.getTokenID() == FIN) {
                break;
            }
            A.avanzar();
            T = A.getToken();
        }
        A.avanzar(); // FINM
    }
    private void saltarCondicional() { // SI
        A.avanzar();
        saltarCondicion();
        saltarSentencia();
    }
    private void saltarCondicion() { // Operador relacional
        saltarExpr();
        A.avanzar();
        saltarExpr();
    }
    private void saltarExpr() {// Expr -> Operando Expr1
        saltarOperando();
        Token T = A.getToken();
        if (T.getTokenID() == SUMA || T.getTokenID() == RESTA || T.getTokenID() == POR || T.getTokenID() == DIV) {
            A.avanzar();
            saltarOperando();
        }
    }
    private void saltarOperando() {
        Token T = A.getToken();
        if (T.getTokenID() == ID || T.getTokenID() == NUM) {
            A.avanzar();
        } else if (T.getTokenID() == PA) {
            A.avanzar();
            saltarExpr();
            if (A.getToken().getTokenID() == PC) {
                A.avanzar();
            }
        }
    }
    public void sentencia(){
        Token T = A.getToken();
        switch(T.getTokenID()){
            case ID:asignacion();
                break;
            case IMPRIMIR:impresion();
                break;
            case ENTRADA:lectura();
                break;
            case MIENTRAS:mientras();
                break;
            case SI:condicional();
                break;
        }
    }
    public void programa(){
        Token T = A.getToken();
        if(esSentencia(T)){
            sentencia();
            programa();
        }
    }
}