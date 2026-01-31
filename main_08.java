// Crie um programa que leia 4 notas, calcule a media aritmetica e imprima o resultado

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_08 {
    public static void main(String[] args){
        
        Locale.setDefault(Locale.US);
        
        Scanner sc = new Scanner(System.in);

        float nota1, nota2, nota3, nota4, soma = 0, media = 0;

        System.out.println("Digite as quatro notas:");
        nota1 = sc.nextFloat();
        nota2 = sc.nextFloat();
        nota3 = sc.nextFloat();
        nota4 = sc.nextFloat();

        soma =  nota1 + nota2+ nota3+ nota4;

        media = soma / 4;

        System.out.printf("Notas: %.2f, %.2f, %.2f, %.2f\n", nota1, nota2, nota3, nota4);
        System.out.printf("Soma: %.2f\nMedia: %.2f\n", soma, media);

        sc.close();

    }
}
