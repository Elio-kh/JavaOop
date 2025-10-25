/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Elio
 */
package assessment1;
import java.util.Random;
import java.util.Scanner;

class Accountt {

    private static int count = 100;
    private int id;
    private String name;
    private String password;
    double balance;


    public Accountt(String n, double b) {
        name = n;
        balance = b;
        id = count++;
        password = generatePassword(); 
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double newb) {
        if (newb > 0) {
            balance = newb;
        } else {
            System.out.println("Balance must be positive.");
        }
    }

    private String generatePassword() {
        Random r = new Random();
        String password = ""; 

       
        char firstChar = (char) (r.nextInt(26) + 'a'); 
        password += firstChar; 
        boolean hasDigit = false;

      
        for (int i = 1; i < 8; i++) {
            if (r.nextBoolean() && i < 7) { 
                char randomChar = (char) (r.nextInt(26) + 'a'); 
                password += randomChar; 
            } else {
                char randomDigit = (char) (r.nextInt(10) + '0'); 
                password += randomDigit; 
                hasDigit = true;
            }
        }

      
        if (!hasDigit) {
            password = password.substring(0, password.length() - 1) + (char) (r.nextInt(10) + '0');
        }

        return password; 
    }

    public String getPassword() {
        return password; 
    }

    public boolean checkLogin(int loginId, String p) {
        return loginId == id && password.equals(p); 
    }

    @Override
    public String toString() {
        return "Account ID: " + id + "\nName: " + name + "\nBalance: $" + balance;
    }
}

/**
 *
 * @author Elio
 */
public class NewClass{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
      
        Account[] accounts = new Account[4]; // Array to store 4 accounts

        // Creating arrays for the 4 accounts
        accounts[0] = new Account("Elio", 1500);
        accounts[1] = new Account("Ali", 900);
        accounts[2] = new Account("Charbe", 2000);
        accounts[3] = new Account("David", 500);

       
        System.out.println("Accounts with balance above 1000:");
        for (Account account : accounts) {
            if (account.getBalance() > 1000) {
                System.out.println(account);
            }
        }
        
       
        System.out.println("Generated Password for the second account: " + accounts[1].getPassword());
        
       
        System.out.print("Enter your ID for login (for the second account): ");
        int id = input.nextInt();
        System.out.print("Enter your password for login: ");
        String password = input.next();
       
     
        if (accounts[1].checkLogin(id, password)) {
            System.out.println("Login successful for account: " + accounts[1].getName());
        } else {
            System.out.println("Login failed. Invalid ID or password.");
        }
    }
}


