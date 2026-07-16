import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        Scanner skener = new Scanner(System.in);

        int[] brojevi = new int[10];
        int sum =0;
        int parni=0;
        int neparni=0;


        for(int i =0; i <10; i++) {
            System.out.print("unesite broj " + (i + 1) + ". ");
            brojevi[i] = skener.nextInt();
            sum += brojevi[i];

            if (brojevi[i] % 2 == 0) {
                parni++;
            } else {
                neparni++;
            }
        }
        int min=0;
        int max=0;

        for (int i =1; i<10;i++){
            if ( brojevi[i] < min){
                min = brojevi[i];
            }
            if (brojevi[i] > max) {
                max = brojevi[i];
            }
        }
        double prosjek = (double) sum/10;



        System.out.println("Najveći broj je: " + max);
        System.out.println("Najmanji broj je: " + min);
        System.out.println("Prosjke iznosi: " + sum);
        System.out.println("Broj parnih brojeva: " + parni);
        System.out.println("Broj neparnih brojeva: " + neparni);
    }
}
