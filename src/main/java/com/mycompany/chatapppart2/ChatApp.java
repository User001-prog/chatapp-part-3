/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapppart2;

import java.util.Scanner;

public class ChatApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login loginObj = new Login();

        System.out.println(loginObj.registerUser());
        boolean loggedIn = loginObj.loginUser();
        System.out.println(loginObj.returnLoginStatus(loggedIn));

        if (loggedIn) {
            System.out.println("Welcome to QuickChat");
            Message.loadStoredMessagesFromJSON();

            int menu = 0;
            while (menu != 3) {
                System.out.println("\n1. Send Messages");
                System.out.println("2. Show recently sent messages");
                System.out.println("3. Quit");
                System.out.println("4. Stored Messages");

                System.out.print("Choose option: ");
                menu = input.nextInt();
                input.nextLine();

                if (menu == 1) {
                    System.out.print("How many messages do you want to send? ");
                    int amount = input.nextInt();
                    input.nextLine();

                    for (int i = 0; i < amount; i++) {
                        System.out.print("Enter recipient number: ");
                        String recipient = input.nextLine();
                        System.out.print("Enter message: ");
                        String text = input.nextLine();

                        System.out.println("\n1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");
                        System.out.print("Choose option: ");
                        int option = input.nextInt();
                        input.nextLine();

                        String flag = (option == 1) ? "Sent" : (option == 3) ? "Stored" : "Disregard";

                        Message msg = new Message(recipient, text, flag);
                        System.out.println(msg.checkRecipientCell());
                        System.out.println(msg.checkMessageLength());
                        System.out.println(msg.sentMessage(option));

                        if (option == 1 || option == 3) {
                            System.out.println(msg.printMessages());
                        }
                    }
                } else if (menu == 2) {
                    System.out.println("Recently Sent Messages:");
                    for (Message m : Message.sentMessages) {
                        System.out.println(m.printMessages() + "\n");
                    }
                } else if (menu == 4) {
                    storedMessagesMenu(input);
                } else if (menu == 3) {
                    System.out.println("Goodbye");
                }
            }
        }
    }

    private static void storedMessagesMenu(Scanner input) {
        int choice = 0;
        while (choice != 7) {
            System.out.println("\n--- Stored Messages ---");
            System.out.println("1. Display sender and recipient of all stored messages");
            System.out.println("2. Display the longest stored message");
            System.out.println("3. Search for a message ID");
            System.out.println("4. Search for all messages for a particular recipient");
            System.out.println("5. Delete a message using the message hash");
            System.out.println("6. Display a report of all stored messages");
            System.out.println("7. Back to main menu");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> Message.displayStoredSenderRecipient();
                case 2 -> Message.displayLongestStoredMessage();
                case 3 -> {
                    System.out.print("Enter Message ID: ");
                    Message.searchByMessageID(input.nextLine());
                }
                case 4 -> {
                    System.out.print("Enter recipient number: ");
                    Message.searchByRecipient(input.nextLine());
                }
                case 5 -> {
                    System.out.print("Enter Message Hash: ");
                    Message.deleteByHash(input.nextLine());
                }
                case 6 -> Message.displayFullReport();
                case 7 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid option");
            }
        }
    }
}