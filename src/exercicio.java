import java.sql.SQLOutput;
import java.util.Scanner;
public class exercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String r;

        do {
            System.out.println("Insira sua idade");
            int idade = sc.nextInt();

            System.out.println("Insira seu nome");
            String nome = sc.next();

            System.out.printf("%d %s%n", idade, nome);

            System.out.println("Para fazer novamente, digite S");
            r = sc.next();
        } while(r.equalsIgnoreCase("S"));

    }
}