/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapppart2;


import java.util.Scanner;

public class Login {

    public static String username;
    String password;
    String cellphone;

    Scanner input = new Scanner(System.in);

    public boolean checkUserName(String user) {
        return user.contains("_") && user.length() <= 5;
    }

    public boolean checkPasswordComplexity(String pass) {
        boolean capital = false;
        boolean number = false;
        boolean special = false;

        if (pass.length() < 8) return false;

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (Character.isUpperCase(c)) capital = true;
            if (Character.isDigit(c)) number = true;
            if (!Character.isLetterOrDigit(c)) special = true;
        }
        return capital && number && special;
    }

    public boolean checkCellPhoneNumber(String number) {
        return number.matches("\\+27\\d{9}");
    }

    public String registerUser() {
        System.out.print("Enter username: ");
        String user = input.nextLine();

        if (!checkUserName(user)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no longer than five characters";
        }
        username = user;

        System.out.print("Enter password: ");
        String pass = input.nextLine();
        if (!checkPasswordComplexity(pass)) {
            return "Password is not correctly formatted; please ensure the password contains at least 8 characters, a capital letter, a number and a special character";
        }
        password = pass;

        System.out.print("Enter cellphone number: ");
        String phone = input.nextLine();
        if (!checkCellPhoneNumber(phone)) {
            return "Cellphone number is not correctly formatted";
        }
        cellphone = phone;

        return "Registration successful";
    }

    public boolean loginUser() {
        System.out.print("Enter username: ");
        String user = input.nextLine();
        System.out.print("Enter password: ");
        String pass = input.nextLine();
        return user.equals(username) && pass.equals(password);
    }

    public String returnLoginStatus(boolean status) {
        return status ? "Welcome back" : "Username or password incorrect, please try again";
    }
}

