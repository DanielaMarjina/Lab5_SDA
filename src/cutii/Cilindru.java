package cutii;

public class Cilindru implements ICutie{
    private double raza;
    private double inaltime;

    public Cilindru(double raza, double inaltime) {
        this.raza = raza;
        this.inaltime = inaltime;
    }

    @Override
    public String toString() {
        return "Cutie - Cilindru{" +
                "r=" + raza +
                ", h=" + inaltime +
                "}";
    }

    @Override
    public double getSuprafataTotala() {
        return 2*Math.PI*raza*(raza+inaltime);
    }

    @Override
    public double getLungimePanglica() {
        double lung = 2 * 2 * Math.PI * raza + lnod;
        return Math.round(lung);
    }

    @Override
    public double pret() {
        return ICutie.super.pret();
    }
}
