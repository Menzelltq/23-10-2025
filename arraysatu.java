package Array;
import java.util.Scanner;
public class arraysatu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah alamat yang ingin disimpan: ");
        int jumlah = input.nextInt();
        String[] alamat = new String[jumlah];
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan alamat ke-" + (i + 1) + ": ");
            alamat[i] = input.next();
        }
        System.out.println("Alamat yang disimpan:");
        for (int i = 0; i < alamat.length; i++) {
            System.out.println((i + 1) + ". " + alamat[i] + " (index ke-" + i + ")");
        }
        input.close();
    }
}
