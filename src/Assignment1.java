/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Elio
 */
    import java.util.Random;

public class Assignment1 {
    

public class Account{
    private int id;
    private String name;
    private String password;
    private double balance;
    private int count = 100; // Start from 101 (incremented before assignment)

    // Constructor
    public Account(String name, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.id = ++count;
        this.name = name;
        this.balance = balance;
        this.password = generatePassword();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balance = balance;
    }

    // Generate a random 8-character password with at least one number
    private String generatePassword() {
        Random rand = new Random();
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder password = new StringBuilder();

        // Ensure first character is a letter
        password.append(characters.charAt(rand.nextInt(52)));

        // Generate the remaining 7 characters
        boolean hasNumber = false;
        for (int i = 1; i < 8; i++) {
            char c = characters.charAt(rand.nextInt(characters.length()));
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            password.append(c);
        }

        // Ensure at least one number is included
        if (!hasNumber) {
            password.setCharAt(rand.nextInt(7) + 1, (char) ('0' + rand.nextInt(10)));
        }

        return password.toString();
    }

    // Login check method
    public boolean checkLogin(int id, String password) {
        return this.id == id && this.password.equals(password);
    }

    // Override toString to return account details (excluding password)
    @Override
    public String toString() {
        return "Account ID: " + id + "\nName: " + name + "\nBalance: $" + balance;
    }
}

}
