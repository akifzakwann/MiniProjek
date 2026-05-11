package adam.kpd;

import java.util.Scanner;
public class test5 {
    public static void main(String[] args) {

    try (Scanner input = new Scanner(System.in)) {
        System.out.println("Masukkan umur anda");
        int umur = input.nextInt();

        if (umur <= 12 ){
            System.out.println("Masih budak");
        } else if(umur > 12){
            System.out.println("Masih remaja");
        } else if (umur >= 18) {
            System.out.println("Sudah dewasa");
        } else {
            System.out.println("Sudah dtua");
        }
    }
}
}
