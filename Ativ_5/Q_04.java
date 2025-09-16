package Ativ_5;
import java.util.Scanner;
public class Q_04 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] numeros = new int[6];

        System.out.println("insira 6 números inteiros ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("número " + (i + 1) + ": ");
            int teste = input.nextInt();
            numeros[i] = teste;
        }
        int maior = numeros[0];
        int menor = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
            if (numeros[i] < menor){
                menor = numeros[i];
        }
        }
    }
}
