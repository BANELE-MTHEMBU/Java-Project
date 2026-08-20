package practice;
import java.util.Scanner;

public class Main {
    private String name;
    private String stdNum;
    private double tuitionFee;

//public Main(){
//// default constructor without parameters.
//}
//A constructor with parameters > non default constructor
public Main(String name,String stdNum,double tuitionFee){
    this.name=name;
    this.stdNum=stdNum;
    this.tuitionFee=tuitionFee;
}

public void setName(String name) {
    this.name = name;
}
public void setStdNum(String stdNum) {
    this.stdNum = stdNum;
}
public void setTuitionFee(double tuitionFee) {
    this.tuitionFee = tuitionFee;
}

public String getName() {
    return name;
}
public String getStdNum() {
    return stdNum;
}
public double getTuitionFee() {
    return tuitionFee;
}

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Enter your name: ");
    String name = input.nextLine();
    System.out.printf("Enter your std number: ");
    String stdNum = input.nextLine();
    System.out.printf("Enter your tuition fee: ");
    double tuitionFee = input.nextDouble();

    Main obj = new Main(name, stdNum, tuitionFee);
//    obj.setName(input.next());
//    obj.setStdNum(input.next());
//    obj.setTuitionFee(input.nextDouble());
    System.out.printf("The name of the account holder is: %s%n", obj.getName());
    System.out.printf("The student number is: %s%n", obj.getStdNum());
    System.out.printf("The tuition fee is: %s%n", obj.getTuitionFee());
    }
}
