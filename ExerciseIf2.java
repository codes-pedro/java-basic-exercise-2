package EXERCISES;

import java.util.Scanner;

public class ExerciseIf2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);

        System.out.println("Digite a 1º nota da média aritimética: ");
        float notaUm = scanner.nextFloat();

        System.out.println("Digite a 2º nota da média aritimética:: ");
        float notaDois = scanner.nextFloat();

        System.out.println("Digite a 3º da média aritimética:: ");
        float notaTres = scanner.nextFloat();

        float mediaAritimetica = ((notaUm + notaDois + notaTres) / 3);

        System.out.println(("A média aritimética é: ") + mediaAritimetica);

        System.out.println("-------------------------------");

        System.out.println("Digite a 1º nota da média: ");
        float notaUm1 = scanner.nextFloat();

        System.out.println("Digite a 2º nota da média");
        float notaDois2 = scanner.nextFloat();

        System.out.println("Digite a 3º nota da média");
        float notaTres3 = scanner.nextFloat();

        float mediaM = ((notaUm1 + notaDois2 + notaTres3) / 2);

        System.out.println("A média é: " + mediaM);

        System.out.println("-------------------------------");

        System.out.println("A soma das médias é: " + mediaAritimetica + mediaM);

        System.out.println("-------------------------------");

        float mediaDasMedias = ((mediaAritimetica + mediaM) / 2);

        System.out.println("A média das médias é:" + mediaDasMedias);

    }
}
