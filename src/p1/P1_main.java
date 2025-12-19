package p1;

import java.util.Random;
import java.util.Arrays;

public class P1_main {
    public static void main(String[] args){
        //methode 1
        System.out.println(Arrays.toString(randomArray(3)));
        //methode2
        System.out.println(Arrays.toString(randomArray2(4)));
        //Methode3
        System.out.println(Arrays.toString(randomArray3()));
        //Methode4
        System.out.println(Arrays.toString(randomArray4(4)));

    }
    public static int [] randomArray(int x){
        Random generator = new Random();  //muss man immer hinzufügen
        int [] Array= new int [x];
        for(int i=0;i<x;i++){
            Array[i]=generator.nextInt(x);
        }
        return Array;
    }
    public static int [] randomArray2(int x){
        Random generator = new Random();
        int [] Array= new int [x];
        for(int i=0;i<x;i++){
            Array[i]=generator.nextInt(0,x); // erste Zahl ist inklusive und die letzte zahl ist exklusive
        }
        return Array;
    }
    public static int [] randomArray3(){
        Random generator = new Random();
        int [] Array= new int [6];
        for(int i=0;i<6;i++){
            Array[i]=generator.nextInt(55,76);
        }
        return Array;
    }
    public static int [] randomArray4(int n) {
        Random generator = new Random();
        int[] Array = new int[n + 1];
        int summe = 0;
        for (int i = 0; i < n; i++) {
            Array[i] = generator.nextInt(1, 51);
            summe += Array[i];
        }
        int Mittelwert = 0;
        Mittelwert = summe / n;
        Array[n] = Mittelwert;
        return Array;

    }


}
