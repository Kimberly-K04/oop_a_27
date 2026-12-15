package Kimberly;

import java.util.Scanner;

public class Hello {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name1 = input.next(); // get the first word from the input
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        double balance = input.nextDouble();
        int num1 = Integer.parseInt(input.nextLine());
        double num2 = Double.parseDouble(input.nextLine());
        
        System.out.println("Name: " + name1);
        System.out.println("Age: " + age);
        System.out.println("Balance: " + balance);
        System.out.println("Number: " + num1);
        System.out.println("Number 2: " + num2);
    }
    public static void getValues(){}
}
