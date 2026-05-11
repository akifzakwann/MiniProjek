package adam.kpd;

import java.util.Scanner;

public class gngj {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan nombor anda");
        int nombor = input.nextInt();

        if (nombor %2 == 0){
            System.out.println(nombor + " adalah angka genap");
        } else{
            System.out.println(nombor + " adalah angka ganjil");
        }
    }
}
