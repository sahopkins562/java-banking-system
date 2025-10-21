/*
 * Student Name: Samiyah Hopkins
 * Date: September 30, 2025
 * Class / Section: COMP 167 - Section 02
 * Description: This class models a bank account for a Customer.
 *              Each account has a type, unique account number, a balance, and
 *              an ArrayList of transactions.
 */
package edu.ncat.cyberbankbackend;

import java.util.ArrayList;


public class Account {
    // Private instance variables
    private AccountType accountType;
    private String accountNumber;
    private double balance;
    private ArrayList<Transaction> transactions;

    // Default constructor initializes account with empty values, and an empty transaction list
    public Account(){
        accountType = null;
        accountNumber = "";
        balance = 0.0;
        transactions = new ArrayList<>();
    }

    // Getters and Setter methods
    public AccountType getAccountType(){
        return accountType;
    }

    public void setAccountType(AccountType accountType){
        this.accountType = accountType;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    // These methods manage the list of transactions for the account
    public int getTransactionSize(){
        return transactions.size();
    }
    public Transaction getTransaction(int index){
        return transactions.get(index);
    }

    public void setTransaction(int index, Transaction transaction) {
        transactions.set(index, transaction);
    }


    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }


    public Transaction removeTransaction(int index) {
        return transactions.remove(index);
    }

    // Returns the complete string as a representation of the account
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();

        // Account info on separate lines
        builder.append(accountType).append("#").append(accountNumber).append("#").append(balance)
                .append("#").append(transactions.size());

        // Transactions
        for (Transaction transaction : transactions) {
            builder.append("\n").append(transaction.toString());
        }

        return builder.toString();
    }




}
