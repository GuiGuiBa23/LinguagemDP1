import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Informe seu peso e altura%n");

        double peso = sc.nextDouble();
        double altura = sc.nextDouble();
        double imc = peso/(altura*altura);
        System.out.printf("%.2f%n", imc);

        if (imc <= 18.05 && imc < 24.99){
            System.out.printf("Você está abaixo do peso%n");
        }
        else if (imc <= 24 && imc < 25) {
            System.out.printf("Você está no seu peso normal%n");
        } else if (imc <=25 && imc < 29) {
            System.out.printf("Você está com sobrepeso%n");
            }
        else {
            System.out.printf("Você está obeso%n");
        }




        sc.close();
    }
}