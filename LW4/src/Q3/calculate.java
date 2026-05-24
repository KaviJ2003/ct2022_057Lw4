package Q3;

import java.util.Scanner;

public class calculate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the radius of the inner circle (ri): ");
        double ri = input.nextDouble();


        System.out.print("Enter the radius of the outer circle (ro): ");
        double ro = input.nextDouble();


        circle innerCircle = new circle(ri);
        circle outerCircle = new circle(ro);

        double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();

        System.out.println("The area of the shaded circular region is: " + shadedArea);


    }
}