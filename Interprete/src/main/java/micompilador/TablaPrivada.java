package micompilador;

import java.util.Locale;

public class TablaPrivada {

   private RegistroPR V[];

   public TablaPrivada()
   {
       V = new RegistroPR[5];
       V[0] = new RegistroPR("ENTRADA",new Token(IdentificadoresToken.ENTRADA));
       V[1] = new RegistroPR("IMPRIMIR",new Token(IdentificadoresToken.IMPRIMIR));
       V[2] = new RegistroPR("SI",new Token(IdentificadoresToken.SI));
       V[3] = new RegistroPR("MIENTRAS",new Token(IdentificadoresToken.MIENTRAS));
       V[4] = new RegistroPR("FINM",new Token(IdentificadoresToken.FINM));
   }

   public int existe(String cad)
   {
            boolean sw=false;
            int pos=-1;
            int i = 0;
            while ((!sw)&&(i<=4))
            {
                if (V[i].getNombre().equals(cad.toUpperCase()))
                {
                    sw = true;
                    pos = i;
                }
                i++;
            }
            return pos;
   }

        Token getToken(int pos)
        {
            return V[pos].getToken();
        }

}

