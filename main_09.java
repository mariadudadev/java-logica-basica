//Crie um programa que receba um n´umero inteiro e imprima o seu antecessor e sucessor

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_09 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
         
        int num;

        System.out.println("Digite um numero:");
        num = sc.nextInt();

        System.out.printf("Antecessor:%d\nNumero:%d\nSucessor:%d\n", num - 1, num, num + 1);

        sc.close();
    }    
}
