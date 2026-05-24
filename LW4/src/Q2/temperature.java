package Q2;

import java.util.Scanner;
import Q1.Temperature;

public class temperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double inputFahrenheit = scanner.nextDouble();


        Temperature temp = new Temperature();

        temp.setFahrenheit(inputFahrenheit);

        System.out.println("Equivalent temperature in Celsius: " + temp.toCelsius());

    }
}