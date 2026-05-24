package Q1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Temperature in Celsius: ");
        double inputCelsius = scanner.nextDouble();


        Temperature temp = new Temperature(inputCelsius);


        System.out.println("Equivalent temperature in Fahrenheit: " + temp.toFahrenheit());


    }
}