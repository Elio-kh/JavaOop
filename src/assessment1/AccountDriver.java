/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package assessment1;

import java.util.Random;
import java.util.Scanner;

class Account {

    private static int count = 100;
    private int id;
    private String name;
    private String password;
    double balance;

    public Account(String name, double balance) {
        if (balance < 0) {
            System.out.println("Balance must be positive.");
        }
        this.id = ++count; 
        this.name = name;
        this.balance = balance;
        this.password = generatePassword();

        // Print account for testing
        System.out.print(("ID: " + this.id + ", Name: " + this.name + ", Password: " + this.password) + "\n");
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance must be positive.");
        }
    }

    private String generatePassword() {
        Random rand = new Random();
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "0123456789";

        StringBuilder password = new StringBuilder();
        password.append(chars.charAt(rand.nextInt(chars.length()))); // First character must be a letter
        for (int i = 1; i < 8; i++) {
            if (rand.nextBoolean()) {
                password.append(chars.charAt(rand.nextInt(chars.length())));
            } else {
                password.append(digits.charAt(rand.nextInt(digits.length())));
            }
        }
        return password.toString();
    }

    public boolean checkLogin(int id, String password) {
        return this.id == id && this.password.equals(password);
    }

    @Override
    public String toString() {
        return "Account ID: " + id + "\nName: " + name + "\nBalance: $" + balance;
    }
}

public class AccountDriver {

    public static void main(String[] args) {
        Account[] accounts = new Account[4]; // Array to store 4 accounts

        // Creating arrays for the 4 accounts
        accounts[0] = new Account("Elio", 1500);
        accounts[1] = new Account("Ali", 900);
        accounts[2] = new Account("Charbe", 2000);
        accounts[3] = new Account("David", 500);

        // Printing accounts with balance above $1000
        System.out.println("Accounts with balance above $1000:");
        for (Account acc : accounts) {
            if (acc.balance > 1000) { 
                System.out.println(acc);
                System.out.println();
            }
        }

        // User login for the 102 user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        System.out.print("Enter Password: ");
        String password = scanner.next();

        // Validate login details
        if (accounts[1].checkLogin(id, password)) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Invalid credentials.");
        }
    }
}
