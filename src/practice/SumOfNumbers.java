package practice;

import java.util.Scanner;
public class SumOfNumbers {
    public static void main(String[] args) {
        int temp = 100;

        if(temp>=25 && temp<=34){
            System.out.println("Warm");
        }else if(temp<25){
            System.out.println("Cold");
        }else if(temp>=35){
            System.out.println("Very hot");
        }
    }
}
