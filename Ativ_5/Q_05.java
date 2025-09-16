package Ativ_5;


public class Q_05 {
    public static void main(String[] args) {


        int[] vetor = {2, 5, 8, 10, 15, 18};
        int pares = 0;
        int impares = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) {
                pares += 1;
            }
            if (vetor[i] % 2 != 0) {
                impares += 1;
            }
        }
        System.out.printf("O número de pares é: " + pares);
    }
}
