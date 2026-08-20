package practice;

import java.util.Scanner;
public class ExerciseOne {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side A: ");
        double sideA = input.nextDouble();

        System.out.print("Enter side B: ");
        double sideB = input.nextDouble();

//        double C = Math.sqrt(sideA * sideA + sideB * sideB);
        double C = Math.sqrt(Math.pow(sideA, 2) + Math.pow(sideB, 2));

//        System.out.println("The hypotenuse is " + C);
        System.out.printf("The hypotenuse is %.3f", C);


    }
}
