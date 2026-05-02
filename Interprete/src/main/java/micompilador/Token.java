package micompilador;

public class Token {

    private IdentificadoresToken tokenID;
    private double atr;

    private String lexema;

    public Token(IdentificadoresToken tokenID, double atr) {
        this.tokenID = tokenID;
        this.atr = atr;
        this.lexema = "";
    }

    public Token(IdentificadoresToken tokenID) {
        this.tokenID = tokenID;
        this.atr = 0;
        this.lexema = "";
    }

    public Token() {
        this(IdentificadoresToken.NADA, 0);
    }

    public IdentificadoresToken getTokenID() {
        return tokenID;
    }

    public void setTokenID(IdentificadoresToken tokenID) {
        this.tokenID = tokenID;
    }

    public double getAtr() {
        return atr;
    }

    public void setAtr(double atr) {
        this.atr = atr;
    }

    public String getLexema() {
        return lexema;
    }

    public void setLexema(String lexema) {
        this.lexema = lexema;
    }

    @Override
    public String toString() {
        return "Token{" +
                "tokenID=" + tokenID +
                ", atr=" + atr +
                ", lexema='" + lexema + '\'' +
                '}';
    }
}
