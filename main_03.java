//Crie um programa que leia tres valores (A, B e C) e apresente como resultado final a soma dos quadrados dos tres valores lidos.

package pratica_01;
import java.util.Locale;
import java.util.Scanner;

public class main_03 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A, B, C, soma = 0;

        System.out.println("Digite tres valores:\n");

        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        A = Math.pow(A, 2.00);
        B = Math.pow(B, 2.00);
        C = Math.pow(C, 2.00);

        soma = A + B + C;

        System.out.printf("A:%.2f\nB:%.2f\nC%.2f\nSoma:%.2f\n", A, B, C, soma);

        sc.close();

    }    
}
