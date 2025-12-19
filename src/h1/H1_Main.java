package h1;

public class H1_Main {

    public static void main(String[] args) {

        PrioListe liste = new PrioListe();

        Patient a = new Patient("Anna", 1);
        Patient b = new Patient("Ben", 10);
        Patient c = new Patient("Clara", 5);
        Patient d = new Patient("David", 7);

        liste.addPatient(a);
        liste.addPatient(b);
        liste.addPatient(c);
        liste.addPatient(d);

        System.out.println(liste.getnextPatient().name); // Anna
        System.out.println(liste.getPositon(a));
    }
}

