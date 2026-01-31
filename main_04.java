//Crie um programa que leia um numero inteiro de 4 digitos e imprima 1 digito por linha.

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_04 {
    public static void main(String[] args){
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int num, mil, cem,dez,uni;

        System.out.println("Digite um numero de quatro digitos:\n");
        num = sc.nextInt();

        
        mil = num/1000;
        cem = (num%1000)/100;
        dez = (num%100)/10;
        uni = (num%10)/1;

        System.out.printf("%d\n%d\n%d\n%d\n", mil, cem, dez, uni);

        sc.close();
    }    
}
