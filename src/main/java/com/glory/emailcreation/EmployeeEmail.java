package com.glory.emailcreation;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;

public class EmployeeEmail {

    public Scanner scan = new Scanner(System.in);

    private String firstname;
    private  String lastname;
    private String email;
    private String password;
    private int mailCapacity = 500;
    private String dept;
    private String alter_email;

    public EmployeeEmail(String name, String name2){
        this.firstname = name;
        this.lastname = name2;
        System.out.println("NEW EMPLOYEE: " + this.firstname.toLowerCase() + " " + this.lastname );


        this.dept = this.setDept();

        this.password = this.generate_password(8);

        this.email = this.generate_email();

    }

    private String generate_email(){
        return this.firstname.toLowerCase() + "." + this.lastname.toLowerCase() + "@" + this.dept.toLowerCase()
                + ".company.com";
    }



    public String setDept(){
        System.out.println(
                "DEPARTMENT CODE\n1 for Sales\n2 for Development\n3 for Accounting\n0 for None");
        boolean flag = false;

        do {
            System.out.println("Enter Department Code: ");
            int choice = scan.nextInt();
            switch (choice){
                case 1:
                    return "Sales";
                case 2:
                    return "Development";
                case 3:
                    return "Accounting";
                case 0:
                    return "None";
                default:
                    System.out.println("**INVALID CHOICE**");
            }
        } while (!flag);
        return null;
    }

private String generate_password(int length){
        Random r = new Random();

        String Capital_chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String Small_chars = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String symbols = "!@#$%&?";
        String values = Capital_chars + Small_chars + numbers +symbols;

        String password = "";
        for (int i = 0; i < length; i++){
            password = password + values.charAt(r.nextInt(values.length()));
        }

        return password;
    }

    public void set_Password(){
        boolean flag = false;
        do {
            System.out.println("ARE YOU SURE YOU WANT TO CHANGE YOUR PASSWORD? (YES/NO): ");
            char choice = scan.nextLine().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                flag = true;
                System.out.println("Enter current password: ");
                String temp = scan.nextLine();
                if (temp.equalsIgnoreCase(this.password)) {
                    System.out.println("Enter new password: ");
                    this.password = scan.nextLine();
                    System.out.println("PASSWORD CHANGED SUCCESSFULLY!");
                } else {
                    System.out.println("Incorrect password!");
                }

            } else if (choice == 'N' || choice == 'n') {
                flag = true;
                System.out.println("PASSWORD CHANGE CANCELED!");

            } else {
                System.out.println("ENTER A VALID CHOICE**");
            }
        } while (!flag);
    }

    public void set_mailCap(){
        System.out.println("Current capacity = " + this.mailCapacity + "mb");
        System.out.println("Enter new capacity: ");
        this.mailCapacity = scan.nextInt();
        System.out.println("MAILBOX CAPACITY CHANGED SUCCESSFULLY!");
    }

    public void alternate_email(){
        System.out.println("Enter new alternate email: ");
        this.alter_email = scan.nextLine();
        System.out.println("ALTERNATE EMAIL SET SUCCESSFULLY!");
    }

    public void getInfo(){
        System.out.println("NAME: " + this.firstname + " " + this.lastname);
        System.out.println("DEPARTMENT: " + this.dept);
        System.out.println("PASSWORD: " + this.password);
        System.out.println("MAILBOX CAPACITY: " + this.mailCapacity + "mb");
        System.out.println("ALTER_EMAIL: " + this.alter_email);

    }

    public void storeFile(){
        try {
            FileWriter into = new FileWriter("C:\\Users\\");
            into.write("First Name: " + this.firstname);
            into.append("Last Name: " + this.lastname);
            into.append("Email: " + this.email);
            into.append("Password: " + this.password);
            into.append("Capacity: " + this.mailCapacity);
            into.append("Alternate mail: " + this.alter_email);
            into.close();
            System.out.println("Stored..");

        } catch (Exception e) {
            System.out.println(e);

        }
    }

    public void readFile(){
        try {
            FileReader file1 = new FileReader("C:\\");
            int i;
            while ((i = file1.read()) != 1){
                System.out.println((char) 1);
            }

            file1.close();
        } catch (Exception e) {
            System.out.println(e);

        }

        System.out.println();
    }

}
