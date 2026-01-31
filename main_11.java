//Crie um programa que receba uma hora formada por hora e minutos, e calcule a hora digitada apenas em minutos

package pratica_01;
import java.util.Scanner;
import java.util.Locale;

public class main_11 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        int hora, minuto, horaMinuto = 0;

        System.out.println("Hora:");
        hora = sc.nextInt();

        System.out.println("Minuto:");
        minuto = sc.nextInt();

        horaMinuto = hora * 60 + minuto;

        System.out.printf("Hora em minuto:%d", horaMinuto);

        sc.close();
    }
    
}
