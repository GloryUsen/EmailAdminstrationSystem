package com.glory.emailcreation;

import java.util.Scanner;

public class EmailApplication {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter First Name:");
        String firstname = scan.nextLine();
        System.out.println("Enter Last Name:");
        String lastname = scan.nextLine();

        EmployeeEmail  newEmail = new EmployeeEmail(firstname, lastname);

        int choice = -1;
        do {
            System.out.println("\n**********\nENTER YOUR CHOICE\n1. Show Info\n2. Change Password"
            + "\n3. Change Mailbox Capacity\n4. Set Alternate Email\n5. Store Data In File\n6. Show File\n7. Exit");

            choice = scan.nextInt();
            switch (choice){
                case 1:
                    newEmail.getInfo();
                    break;
                case 2:
                    newEmail.set_Password();
                    break;
                case 3:
                    newEmail.set_mailCap();
                    break;
                case 4:
                    newEmail.alternate_email();
                    break;
                case 5:
                    newEmail.storeFile();
                    break;
                case 6:
                    newEmail.readFile();
                    break;
                case 7:
                    System.out.println("\nTHANKS!!!");
                    break;
                default:
                    System.out.println("INVALID CHOICE! ENTER AGAIN!");
            }
        }while (choice!=7);

    }
}
