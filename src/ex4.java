import java.sql.SQLOutput;
import java.util.Scanner;
public class ex4 {
    public static void main(String[] args) {

        String r;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Caso escolha 1: Café da Manhã, Caso escolha 2: Almoço ");
            int x = sc.nextInt();
            switch (x) {
                case 1:
                    System.out.println("Bom dia! Nosso Café da Manhã será servido das 6h ás 10h");
                    break;
                case 2:
                    System.out.println("Nosso restaurante abrirá a partir das 13h");
                    break;
                default:
                    System.out.println("Opção Inválida");

            }
           System.out.println("Para ver novamente, digite S");
            r = sc.next();
        } while(r.equalsIgnoreCase("S"));


        }

    }
