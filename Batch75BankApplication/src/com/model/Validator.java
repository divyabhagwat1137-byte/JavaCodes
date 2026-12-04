package com.model;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Validator {

    static Scanner sc = new Scanner(System.in);

    static public String validName() {

        while (true) {

            System.out.print("Enter Account Holder Name : ");

            String name = sc.nextLine();

            if (Pattern.matches("[A-Za-z]+( [A-Za-z]+)*", name)) {
                return name;
            }

            System.out.println("Invalid Name....!");
        }
    }

    static public String validAddress() {

        while (true) {

            System.out.println("Enter Address : ");

            String address = sc.next();

            if (Pattern.matches("[A-Za-z0-9.,/#\\-]+", address)) {
                return address;
            }

            System.out.println("Invalid Address....!");
        }
    }
    
    static public String validAdharCard() {

        while (true) {

            System.out.print("Enter AdharCard No : ");

            String adharcard = sc.next();

            if (Pattern.matches("[2-9][0-9]{11}", adharcard)) {
                return adharcard;
            }
            System.out.println("Invalid Adharcard Card....!");
        }
    }
    
    static public String validEmail() {

        while (true) {
        	System.out.println("Enter Email : ");
            String email = sc.next();

            if (Pattern.matches(
                    "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}",
                    email)) {

                return email;
            }

            System.out.println("Invalid Email....!");
        }
    }
    
    static public String validPanCard() {

        while (true) {

            System.out.print("Enter PanCard No : ");

            String panNo = sc.next();

            if (Pattern.matches("[A-Z]{5}[0-9]{4}[A-Z]", panNo)) {
                return panNo;
            }

            System.out.println("Invalid Pan Card....!");
        }
    }
    
}