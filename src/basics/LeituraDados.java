package basics;
import java.util.Scanner;

public class LeituraDados {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ola mundo: ");
        scan.nextLine();
        scan.close();
    }
}