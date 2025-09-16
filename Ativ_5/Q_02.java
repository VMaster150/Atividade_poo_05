package Ativ_5;

import java.util.Scanner;

public class Q_02 {
    public static void main(String[] args) {
        int[] numeros = {5, 15, 25, 35, 45};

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

