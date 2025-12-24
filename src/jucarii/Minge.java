package jucarii;

import cutii.TipCutie;

public class Minge extends Jucarie{
    public Minge(double l1) {
        super(l1,0,0);
    }


    @Override
    public TipCutie getTipCutie() {
        return TipCutie.CUB;
    }

    @Override
    public double getPret() {
        return 50;
    }

    @Override
    public String toString() {
        return "{Minge, cutie recomandata:"+getTipCutie()+
                ", l1="+getDimensiuni()[0]+"}";
    }
}
