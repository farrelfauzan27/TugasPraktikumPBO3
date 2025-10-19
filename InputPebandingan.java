import java.io.*;
import java.util.*;

public class InputPebandingan {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader (new InputStreamReader(System.in));
        
        System.out.println("Input nama (Scanner) : ");
        String nama1 = sc.nextLine();
        
        System.out.println("Input nama (BufferedReader) : ");
        String nama2 = br.readLine();
        
        System.out.println("Nama 1 : " + nama1);
        System.out.println("Nama 2 : " + nama2);
        
    }
    
}
