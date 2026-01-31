//Crie um programa que receba o salario de um funcionario, calcule e mostre o novo salario, sabendo-se que este sofreu um aumento de 25%

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_05{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        float salario;

        System.out.println("Digite seu salario:");
        salario = sc.nextFloat();

        salario*= 1.25;

        System.out.printf("Salario: %.2f\n", salario);

        sc.close();
    }

}