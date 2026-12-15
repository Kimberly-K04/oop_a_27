package Kimberly;

import java.util.Scanner;

public class Hello {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name1 = input.next(); // get the first word from the input
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        System.out.println("Name: " + name1);
        System.out.println("Age: " + age);
    }
    public static void getValues(){}
}
