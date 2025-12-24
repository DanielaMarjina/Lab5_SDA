package magazin;

import cutii.Cilindru;
import cutii.Cub;
import cutii.ICutie;
import cutii.Paralelipiped;
import jucarii.Avion;
import jucarii.Jucarie;
import jucarii.Minge;
import jucarii.Racheta;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import static java.lang.Boolean.parseBoolean;
import static magazin.RolaPanglica.getRola;

public class Magazin {
    private static List<ICutie> cutii = new ArrayList<>();
    private static List<Jucarie> jucarii = new ArrayList<>();
    private static List<Pachet> listaVanzari = new ArrayList<>();
    private static List<Pachet> listaFisier=new ArrayList<>();

    public Magazin() {
        this.listaVanzari = listaVanzari;
    }

    public static List<Pachet> getListaVanzari() {
        return listaVanzari;
    }

    public void afisVanzari(List <Pachet> lista) {
        float suma=0;
        System.out.println("Vanzari efectuate");
        for (Pachet p : lista) {
            System.out.println(lista.indexOf(p) + ". " + p);
            suma+=p.getPretTotal();
        }
        System.out.println("Suma totala incasata="+suma);

    }

    public void afisPacheteDupaPret(boolean descrescator){
        List <Pachet> sorted=getListaVanzari();
        if (descrescator){
            System.out.println("\nAfisare pachet dupa pret de la mare la mic");
            sorted.sort(Comparator.comparing(Pachet::getPretTotal).reversed());
            for (Pachet p : sorted)
                System.out.println(p);
        }
        if (!descrescator){
            System.out.println("\nAfisare pachet dupa pret de la mic la mare");
            sorted.sort(Comparator.comparing(Pachet::getPretTotal));
            for (Pachet p : sorted)
                System.out.println(p);
        }
    }

    public int cautaPachet(Pachet x){
        boolean gasit=false;
        int index=0;
        for (Pachet p : listaVanzari){
            if (p==x) {
                gasit=true;
                index=listaVanzari.indexOf(p);
            }
        }
        if (gasit)
            return index;
        return -1;
    }

    public void citesteFisier(String numeFisier) throws FileNotFoundException {
        Scanner sc=new Scanner(new File(numeFisier));
        while(sc.hasNextLine()){
            String linie=sc.nextLine();
            if (linie.isEmpty())
                continue;
            String parts[]=linie.split("\\s+");
            String nume=parts[0];
            boolean wantsBox= parts[1].equalsIgnoreCase("da");
            boolean wantsTie= parts[2].equalsIgnoreCase("da");

            Jucarie jucarie=null;
            if (nume.equalsIgnoreCase("Minge"))
                jucarie=new Minge(10);
            else if (nume.equalsIgnoreCase("Avion"))
                jucarie=new Avion(10,20,30);
            else if (nume.equalsIgnoreCase("Racheta"))
                jucarie=new Racheta(10,20);

            if(jucarie!=null) {
                Pachet pachet = new Pachet(jucarie, wantsBox, wantsTie);
                listaFisier.add(pachet);
            }

        }
        sc.close();
        afisVanzari(listaFisier);
    }

    public static void main(String[] args) {
        Paralelipiped cutie1 = new Paralelipiped(10, 20, 30);
        Cub cutie2 = new Cub(40);
        Cilindru cutie3 = new Cilindru(50, 60);
        cutii.add(cutie1);
        cutii.add(cutie2);
        cutii.add(cutie3);

        System.out.println("===== Demo Cutii (2p) =====");
        System.out.println(cutii);

        Avion jucarie1 = new Avion(15, 25, 35);
        Minge jucarie2 = new Minge(45);
        Racheta jucarie3 = new Racheta(55, 65);
        jucarii.add(jucarie1);
        jucarii.add(jucarie2);
        jucarii.add(jucarie3);
        System.out.println("===== Demo Jucarii (2p) =====");
        System.out.println(jucarii);

        System.out.println("===== Demo Fabrica (1p) =====");
        for (Jucarie j : jucarii) {
            ICutie c = FabricaCutii.creeazaCutie(j);
            System.out.println("Pentru jucaria: " + j);
            System.out.println("cutia:" + c);
        }

        System.out.println("===== Demo Panglica (1p) =====");
        for (Jucarie j : jucarii) {
            ICutie c = FabricaCutii.creeazaCutie(j);
            System.out.println("Pentru cutia:" + c);
            RolaPanglica rola = getRola();
            rola.cumpara(c.getLungimePanglica());
            System.out.println("dupa cumparare:" + rola);

        }

        System.out.println("===== Demo Pachet (1p) =====");
        Pachet p1 = new Pachet(new Minge(10), true, true);
        System.out.println(p1);
        System.out.println("Pret=" + p1.getPretTotal());

        System.out.println("\n===== Demo Magazin (2p) =====");
        Magazin m = new Magazin();
        List<Pachet> vanzari = m.getListaVanzari();
        vanzari.add(new Pachet(new Minge(10), true, true));
        vanzari.add(new Pachet(new Minge(10), true, false));
        vanzari.add(new Pachet(new Minge(10), true, true));
        vanzari.add(new Pachet(new Minge(10), false, false));
        vanzari.add(new Pachet(new Racheta(10, 20), false, false));
        vanzari.add(new Pachet(new Avion(10, 20, 30), false, false));
        vanzari.add(new Pachet(new Avion(10, 20, 30), true, false));
        m.afisVanzari(listaVanzari);
        System.out.println("In rola au mai ramas " +
                RolaPanglica.getRola().getLungime() + " cm");
        m.afisPacheteDupaPret(true);
//        System.out.println(vanzari.get(0));
        System.out.println(m.cautaPachet(vanzari.get(1)));

        System.out.println("Citire fisier");
        try{
        m.citesteFisier("comenzi.txt");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }



    }
}
