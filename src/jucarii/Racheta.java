package jucarii;

import cutii.TipCutie;

public class Racheta extends Jucarie{

    public Racheta(double l1,double l2) {
        super(l1,l2,0);
    }

    @Override
    public TipCutie getTipCutie() {
        return TipCutie.CILINDRU;
    }

    @Override
    public double getPret() {
        return 120;
    }

    public String toString() {
        return "{Racheta, cutie recomandata:"+getTipCutie()+
                ", l1="+getDimensiuni()[0]+
                ", l2="+getDimensiuni()[1]+
                "}";
    }
}
