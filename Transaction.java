/*
 * Student Name: Samiyah Hopkins
 * Date: September 30, 2025
 * Class / Section: COMP 167 - Section 02
 * Description: This class models a bank transaction for an account.
 *              Each transaction has a type, a date, an amount, and a description.
 *              Transactions are used to track all changes to an account's balance.
 */
package edu.ncat.cyberbankbackend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Transaction {
    // Fields that define the details of a single transaction
    private TransactionType transactionType;
    private LocalDate date;
    private double amount;
    private String description;

    // Default constructor initializes an empty transaction
    public Transaction(){
        transactionType = null;
        date = null;
        amount = 0.0;
        description = "";
    }

    // Getters and Setter methods
    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType){
        this.transactionType = transactionType;
    }
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    //Converts the transaction into a string for display
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return transactionType + "#" + date.format(formatter) + "#" + amount + "#" + description;
    }

}
