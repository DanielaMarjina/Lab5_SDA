package magazin;

import cutii.Cilindru;
import cutii.Cub;
import cutii.ICutie;
import cutii.Paralelipiped;
import jucarii.Jucarie;

public class FabricaCutii {
    public static ICutie creeazaCutie(Jucarie j){
        double[] d=j.getDimensiuni();
        switch (j.getTipCutie()){
            case CUB:
                return new Cub(d[0]);
            case CILINDRU:
                return new Cilindru(d[0],d[1]);
            case PARALELIPIPED:
                return new Paralelipiped(d[0],d[1],d[2]);
            default:
                return null;
        }
    }
}
