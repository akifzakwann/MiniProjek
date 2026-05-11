import java.util.Scanner;
public class bmi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Berat");
        double berat = input.nextDouble();
         
        System.out.println("Tinggi");
        double tinggi = input.nextDouble();


        double hasilbmi = berat/ (tinggi*tinggi);

        System.out.println("Bmi:" + hasilbmi);

        

        if (hasilbmi <= 18.5) {
            System.out.println("Bmi: underweight");
        } else if(hasilbmi <= 25) {
            System.out.println("Bmi: normal");
        } else if(hasilbmi <= 30) {
            System.out.println("Bmi: overweight");
        } else {
            System.out.println("Bmi: gemuk");
        }
         
    }
}
