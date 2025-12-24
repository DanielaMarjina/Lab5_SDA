package cutii;

public class Paralelipiped implements ICutie{
    private double latime;
    private double lungime;
    private double inaltime;

    public Paralelipiped(double latime, double lungime, double inaltime) {
        this.latime = latime;
        this.lungime = lungime;
        this.inaltime = inaltime;
    }

    @Override
    public String toString() {
        return "Cutie - Paralelipiped{" +
                "l=" + latime +
                ", L=" + lungime +
                ", h=" + inaltime +
                "}";
    }

    @Override
    public double getSuprafataTotala() {
        return 2*(lungime*latime+lungime*inaltime+latime*inaltime);
    }

    @Override
    public double getLungimePanglica() {
        return 2*(lungime+inaltime)+2*(latime+inaltime)+lnod;
    }

    @Override
    public double pret() {
        return ICutie.super.pret();
    }
}
