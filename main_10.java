//Crie um programa que receba o tamanho do lado de um quadrado e imprima como resultado a sua area

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_10 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        float lado, area = 0;

        System.out.println("Digite o valor do lado:");
        lado = sc.nextFloat();

        area = (float) Math.pow(lado, 2.00);

        System.out.printf("Area do quadrado: %.2f\n", area);

        sc.close();
    }
    
}
