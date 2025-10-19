import java.io.*;

public class HitungBuah {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("Jumlah mangga dibeli: ");
        int mangga = Integer.parseInt(br.readLine());
        
        System.out.println("Jumlah jambu dibeli: ");
        int jambu = Integer.parseInt(br.readLine());
        
        int jambuDiberi = 4*30;
        int manggaBusuk = 15;
        
        int totalBuah = (mangga - manggaBusuk) + (jambu - jambuDiberi);
        System.out.println("Total buah yang masih ada: " + totalBuah);
        
    }
    
}
