package com.pluralsight;

import java.util.Arrays;
import java.util.Scanner;

java.util.Scanner;
public class sandwichshop {
    public static void main(String[] args) {
 //
 //        Prompt the user for the size of the sandwich (1 or 2):
 //       a. 1: Regular: base price $5.45
//        b. 2: Large: base price $8.95
 //       Prompt the user for their age:
 //       a. Student (17 years old or younger) – receive a 10% discount
 //       b. Seniors (65 years old or older) – receive a 20% discount
//        Display the cost of the sandwich to the screen
        Scanner keyboard = new Scanner(System.in);
        double regular = 5.45;
        double large = 8.95;
        double grandTotal = 0;


        System.out.print("Please enter the size of the sandwich (1 for regular and 2 for large):");
        int size = keyboard.nextInt();

        System.out.print("Enter your age for discount: ");
        int age = keyboard.nextInt();
        if (size==1) {
            grandTotal = regular;
        } else if (size==2) {
            grandTotal = large;
        } else {
            System.out.println("Wrong option please restart");
        }

        if (age <= 17) {
            grandTotal*=0.9;
        } else if (age >= 65) {
            grandTotal *= 0.8;
        }
        System.out.println("Your order total is: $" + grandTotal);




        }


        }







}
