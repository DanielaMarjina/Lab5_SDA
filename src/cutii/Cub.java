package cutii;

import magazin.RolaPanglica;

public class Cub implements ICutie{
    private double lungime;

    public Cub(double lungime) {
        this.lungime = lungime;
    }

    @Override
    public String toString() {
        return "Cutie - Cub{" +
                "l=" + lungime +
                "}";
    }

    @Override
    public double getSuprafataTotala() {
        return 6*lungime*lungime;
    }

    @Override
    public double getLungimePanglica() {
        return 4*lungime+lnod;
    }

    @Override
    public double pret() {
        return ICutie.super.pret();
    }
}
