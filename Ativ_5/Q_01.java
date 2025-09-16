package Ativ_5;

import java.util.Scanner;
public class Q_01 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};
        System.out.println(numeros[0]);
        System.out.println(numeros[1]);
        System.out.println(numeros[2]);
        System.out.println(numeros[3]);
        System.out.println(numeros[4]);

        Scanner input = new Scanner(System.in);
        int op = input.nextInt();

        switch (op){
            case 1 -> {System.out.println(numeros[0]);}
            case 2 -> {System.out.println(numeros[1]);}
            case 3 -> {System.out.println(numeros[2]);}
            case 4 -> {System.out.println(numeros[3]);}
            case 5 -> {System.out.println(numeros[4]);}
        }





    }
}
