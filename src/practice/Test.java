package practice;

import java.util.Scanner;
public class Test {

    public static void main(String[] args) {
        int avg, total = 0;
        int di = 2, dec = 4;
        Scanner input = new Scanner(System.in);


        for(int counter=0;counter<5;counter++){
            System.out.printf("%d ", counter);
            total += counter;
            avg = total / 5;

        }
        System.out.printf("%nThe total is: %d%n", total);
        int counter = 1;
        while (counter <= 10) {
            System.out.printf("%d ", counter);
            counter +=2;
        }






    }
}
