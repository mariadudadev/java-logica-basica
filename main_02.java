//Crie um programa que leia uma temperatura em graus Celsius e apresente a conversao em graus Fahrenheit.

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_02 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        double celsius, fahrenheit;

        System.out.println("Temperatura em Celsius:\n");
        celsius = sc.nextDouble();

        fahrenheit = celsius * (9.0/5.0) + 32.0;

        System.out.printf("Temperatura em Fahrenheit: %.1f\n", fahrenheit);

        sc.close();

    }
}
