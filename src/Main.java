import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o seu primeiro número");
        int n1 = scanner.nextInt();
        System.out.println("Digite o seu segundo número");
        int n2 = scanner.nextInt();

        if (n1 > n2) {
            System.out.println("O maior número é: " + n1);
        } else if (n2 > n1) {
            System.out.println("O maior número é: " + n2);
        } else {
            System.out.println("Seus números são iguais");
        }
        scanner.close();
    }
}
