//Crie um programa que receba o ano de nascimento de uma pessoa e o ano atual, calcule e mostre a idade desta pessoa, e quantos anos essa pessoa tera em 2042.

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_06 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
        
        int idade, anoAtual, ano2042 = 0;

        System.out.println("Sua idade atual:");
        idade = sc.nextInt();

        System.out.println("Ano atual:");
        anoAtual = sc.nextInt();

        ano2042 = 2042 - anoAtual;

        idade = idade + ano2042;

        System.out.printf("Idade em 2042:%d\n", idade);
        
        sc.close();
    }
    
}
