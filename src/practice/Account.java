package practice;

import java.util.Scanner;

public class Account {
    private String name;
    private String surname;
    private int id;
    private String email;

    public Account(){

    }

    public Account(String name, String surname, int id, String email) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.email = email;
    }

    public void setSurname(String surname){
        this.surname = surname;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setID(int id){
        this.id = id;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public String getSurname(){
        return this.surname;
    }
    public String getName(){
        return name;
    }
    public int getID(){
        return id;
    }
    public String getEmail(){
        return email;
    }

    public static void main(String[] args) {
        Account myAccount = new Account();
//        Account myAccount1 = new  Account("Ben", "Martin", 9293, "business@gmail.com");
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String theName = input.nextLine();
        System.out.print("Enter your surname: ");
        String theSurname = input.nextLine();
        System.out.print("Enter your ID: ");
        int theID = input.nextInt();
        System.out.print("Enter your email: ");
        String theEmail = input.nextLine();
//        System.out.printf("%s%n", myAccount.getSurname());
//        System.out.printf("%s%n", myAccount.getName());
        myAccount.setName(theName);
        myAccount.setSurname(theSurname);
        myAccount.setID(theID);
        myAccount.setEmail(theEmail);

        System.out.print("Your name is: ");
        System.out.printf(myAccount.getName()+"\n");
        System.out.print("Your surname is: ");
        System.out.printf("%s%n", myAccount.getSurname());
        System.out.printf("%s%d%n","Your ID is: ", myAccount.getID(),myAccount.getID());
        System.out.print(myAccount.getEmail());

    }
}
