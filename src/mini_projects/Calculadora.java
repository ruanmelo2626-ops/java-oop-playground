package mini_projects;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("---Calculadora---");

        System.out.print("   Operacões\n   soma(1)\n   subtracao(2)\n   divisao(3)\n   multiplicacao(4)\n>>>");
        int operation = scan.nextInt();

        System.out.print("Digite o primeiro número: ");
        int n1 = scan.nextInt();

        System.out.print("Digite o segundo número: ");
        int n2 = scan.nextInt();

        System.out.print("\nO resultado é: ");
        switch (operation) {
            case 1:
                System.out.println(n1 + n2);
                break;
            case 2:
                System.out.println(n1 - n2);
                break;
            case 3:
                System.out.println(n1 / n2);
                break;
            case 4:
                System.out.println(n1 * n2);
                break;
        }
        scan.close();
    }
}