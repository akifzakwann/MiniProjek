package adam.kpd;

public class test6 {
    public static void main(String[] args) {
    
    int berat,tinggi;
    
    berat = 44;
    tinggi = 164;

    System.out.println("Syarat untuk bermain waterpark");


    if (berat >= 45 && tinggi >= 164) {
        System.out.println("anda layak untuk bermain");
    } else {
        System.out.println("anda tidak layak untuk bermain");
    }


    if (berat >= 45 || tinggi >= 164) {
        System.out.println("anda layak untuk bermain");
    } else {
        System.out.println("anda tidak layak untuk bermain");
    }

    

    
}
}