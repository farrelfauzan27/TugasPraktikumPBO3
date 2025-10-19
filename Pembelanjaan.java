import java.io.*;

public class Pembelanjaan {
    public static void main(String[] args) throws IOException {
        DataInputStream dis = new DataInputStream(System.in);
        
        System.out.println("Nama : ");
        String nama = dis.readLine();
        
        System.out.println("Total Belanja : ");
        double totalBelanja = Double.parseDouble(dis.readLine());
        
        System.out.println("Diskon : ");
        double diskon = Double.parseDouble(dis.readLine());
        
        double totalBayar = totalBelanja - (totalBelanja * diskon / 100);
        
        System.out.println("Bayar : ");
        double bayar = Double.parseDouble(dis.readLine());
        
        double kembalian = bayar - totalBayar;
        
        System.out.println("\n===STRUK PEMBAYARAN===");
        System.out.println("Nama : " + nama);
        System.out.println("Total Belanja : " + totalBelanja);
        System.out.println("Diskon : " + diskon);
        System.out.println("Total Bayar : " + totalBayar);
        System.out.println("Uang Bayar : " + bayar);
        System.out.println("Kembalian : " + kembalian);
        
}
    
    
}
