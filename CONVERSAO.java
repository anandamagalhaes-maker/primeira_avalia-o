
package constante;

import java.util.Scanner;

public class CONVERSAO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a temperatura em °C");
        double temperatura = sc.nextDouble();

        double F = (temperatura * 9 / 5) + 32;

        double K = temperatura + 273.15;

        System.out.println("Temperatura em Celsius: " + temperatura + " ° C");

        System.out.println("temperatura em Fahrenheit: " + F + " °F");

        System.out.println("temperatura em Kelvin: " + K + " °K");


    }
}