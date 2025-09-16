package Ativ_5;
import java.util.Scanner;

public class Q_09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] vetor = {2, 5, 4, 8, 10};
                System.out.println("Digite um número:");
                int num = input.nextInt();

                for (int i=0;i<vetor.length;i++){
                    int multi = vetor[i] * num;
                    System.out.println("Por " + vetor[i] + " = " + multi);
                }
            }
        }

