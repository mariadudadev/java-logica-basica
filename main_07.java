//Crie um programa que receba o valor de volume em metros cubicos m3 e apresente-o convertido em litros

package pratica_01;
import java.util.Locale;
import java.util.Scanner;

public class main_07 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        float metrosCubicos, litros = 0;

        System.out.println("Insira a medida em metros cubicos:");
        metrosCubicos = sc.nextFloat();

        litros = 1000 * metrosCubicos;

        System.out.printf("%.2f metros cubicos = %.2f litros\n", metrosCubicos, litros);

        sc.close();
    }
}
