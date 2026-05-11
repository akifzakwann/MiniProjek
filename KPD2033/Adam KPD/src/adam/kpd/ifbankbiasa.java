package adam.kpd;

import java.util.Scanner;
public class ifbankbiasa {
    public static void main(String[] args) {
        

        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jantina anda M/F");

        char jantina = input.next().charAt(0);

        System.out.println("Masukkan umur anda");

        int umur = input.nextInt();

        System.out.println("Masukkan gaji anda");

        double gaji = input.nextDouble();

        if (jantina == 'M' && umur >= 25 && gaji >= 25000 ) {
            System.out.println("Anda layak meminjam");
        } else if (jantina == 'm' && umur >= 25 && gaji >= 25000) {
            System.out.println("Anda layak meminjam");
        } else if (jantina == 'F' && umur >= 20 && gaji >= 30000) {
            System.out.println("Anda layak meminjam");
        } else if (jantina == 'f' && umur >= 20 && gaji >= 30000) {
            System.out.println("Anda layak meminjam");
        } else {
            System.out.println("Anda tidak layak");
        }  
    }
}
