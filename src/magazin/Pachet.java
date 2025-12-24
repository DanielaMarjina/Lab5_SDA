package magazin;

import cutii.ICutie;
import jucarii.Jucarie;

import static magazin.RolaPanglica.getRola;

public class Pachet {
    private Jucarie jucarie;
    private double pretTotal;
    private ICutie cutie;
    private double lungPanglica=0;

    public Pachet(Jucarie jucarie,boolean cereCutie,boolean cerePanglica) {
        this.jucarie=jucarie;
        this.pretTotal= jucarie.getPret();
        if(cereCutie) {
            cutie=FabricaCutii.creeazaCutie(jucarie);
            this.pretTotal+=cutie.pret();
            if(cerePanglica){
                lungPanglica+=cutie.getLungimePanglica();
                if(getRola().cumpara(lungPanglica))
                    pretTotal+=lungPanglica*getRola().getCostUnitate();
            }

        }
    }



    public double getPretTotal(){
        return pretTotal;
    }

    @Override
    public String toString() {
        String s= "Pachet{jucarie=" + jucarie;
        if (cutie!=null)
            s+=", impachetat in " + cutie;
        if (lungPanglica>0)
            s+=", lungPanglica="+lungPanglica+ "}";
        s+="\nPret="+pretTotal;
        return s;
    }
}
