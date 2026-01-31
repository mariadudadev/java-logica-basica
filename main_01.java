//Crie um programa que leia um n´umero real e imprima o resultado do quadrado desse numero.

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_01{
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        float num, quadrado;

        System.out.println("Digite um numero real no formato *0.00*\n");
        num = sc.nextFloat();

        quadrado = (float) Math.pow(num,2.00);

        System.out.printf("Quadrado: %.2f\n", quadrado);

        sc.close();
    }
}