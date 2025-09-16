package Ativ_5;
import java.util.Scanner;

public class Q_07 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[5];
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.printf("digite sua " + (i + 1) + " nota");
            notas[i] = input.nextDouble();
            soma += notas[i];

            }
        double media = soma / notas.length;
        if (media >= 7){
            System.out.println("Você foi aprovado");
            System.out.printf("sua média foi" + media);
        }
            if (media < 7){
                System.out.println("Você está reprovado");
                System.out.printf("sua média foi %.2f: ", media);
        }





    }

}
