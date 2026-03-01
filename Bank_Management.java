package com.Trainner;

import java.util.*;

// Interface
interface BankOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
}

// Abstract Class
abstract class Account implements BankOperations {
    private String accountNumber;
    private String holderName;
    protected double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited Successfully!");
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public abstract void withdraw(double amount);

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

// Savings Account
class SavingsAccount extends Account {

    public SavingsAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
            System.out.println("Withdraw Successful!");
        } else {
            System.out.println("Minimum balance of 500 required!");
        }
    }
}

// Current Account
class CurrentAccount extends Account {

    public CurrentAccount(String accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdraw Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

// Bank Class
class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("Account Created Successfully!");
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }

    public void deleteAccount(String accNo) {
        Account acc = findAccount(accNo);
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account Deleted Successfully!");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    public void displayAllAccounts() {
        for (Account acc : accounts) {
            acc.displayDetails();
            System.out.println("------------------------");
        }
    }
}

// Main Class
public class BankManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter Account Number:");
                    String accNo = sc.next();
                    System.out.println("Enter Holder Name:");
                    String name = sc.next();
                    System.out.println("Enter Initial Balance:");
                    double balance = sc.nextDouble();
                    System.out.println("1. Savings  2. Current");
                    int type = sc.nextInt();

                    if (type == 1) {
                        bank.createAccount(new SavingsAccount(accNo, name, balance));
                    } else {
                        bank.createAccount(new CurrentAccount(accNo, name, balance));
                    }
                    break;

                case 2:
                    System.out.println("Enter Account Number:");
                    accNo = sc.next();
                    Account acc = bank.findAccount(accNo);
                    if (acc != null) {
                        System.out.println("Enter Amount:");
                        acc.deposit(sc.nextDouble());
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 3:
                    System.out.println("Enter Account Number:");
                    accNo = sc.next();
                    acc = bank.findAccount(accNo);
                    if (acc != null) {
                        System.out.println("Enter Amount:");
                        acc.withdraw(sc.nextDouble());
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Enter Account Number:");
                    accNo = sc.next();
                    acc = bank.findAccount(accNo);
                    if (acc != null) {
                        acc.checkBalance();
                    } else {
                        System.out.println("Account Not Found!");
                    }
                    break;

                case 5:
                    bank.displayAllAccounts();
                    break;

                case 6:
                    System.out.println("Enter Account Number:");
                    accNo = sc.next();
                    bank.deleteAccount(accNo);
                    break;

                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);
            }
        }
    }
}
