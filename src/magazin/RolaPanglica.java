package magazin;

public class RolaPanglica {
    private static RolaPanglica instance=null;
    private double lungime_disponibila;
    private double costUnitate=0.01;

    private RolaPanglica(){
        this.lungime_disponibila=10000;
    }

    public static RolaPanglica getRola(){
        if(instance==null)
            instance=new RolaPanglica();
        return instance;
    }

    public double getLungime(){
        return lungime_disponibila;
    }

    public double getCostUnitate(){
        return costUnitate;
    }

    public boolean cumpara(double lung){
        if (lung>lungime_disponibila){
            instance=new RolaPanglica();
        }
        lungime_disponibila-=lung;
        return true;
    }

    @Override
    public String toString() {
        return "{RolaPanglica, disponibil=" + lungime_disponibila+"}";
    }
}
