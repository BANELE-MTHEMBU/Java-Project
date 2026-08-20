package practice;

import java.util.Scanner;
public class ExerciseTwo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the mark:");
        int mark = input.nextInt();

        if(mark>=50 && mark <= 74){
            System.out.println("passed");
        }else if(mark>74 && mark<=100){
            System.out.println("Distiction");
        }else if (mark>=0){
            System.out.println("Failed");
        }else{
            System.out.println("Invalid mark");
        }

//        for(int i =0;i<=100; i++){
//            if(i%2==0){
//                System.out.print(i + " ");
//            }
//        }
//        int mark = 170;
//        if(mark<50){
//            System.out.println("Fail");
//        }else if(mark>50){
//            System.out.println("Passed");
//        }else if(mark > 75 && mark<100){
//            System.out.println("Distinction");
//        }else {
//            System.out.println("Invalid Input");
//        }


    }
}
