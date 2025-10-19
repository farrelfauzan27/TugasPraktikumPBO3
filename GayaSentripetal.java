import java.util.Scanner;

public class GayaSentripetal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukan massa (kg): ");
        double m = input.nextDouble();
        
        System.out.println("Masukan kecepatan (m/s): ");
        double v = input.nextDouble();
        
        System.out.println("Masukan jari jari(m): ");
        double r = input.nextDouble();
        
        double Fc = (m*v*v)/r;
        
        System.out.println("Gaya Sentripetal (N): "+ Fc);
    }
    
}
