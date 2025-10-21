/*
 * Student Name: Samiyah Hopkins
 * Date: September 30, 2025
 * Class / Section: COMP 167 - Section 02
 * Description: This class models the information that each Customer will have.
 *              A customer has personal details, ID, login security, and a collection of accounts.
 *              Accounts are stored in an ArrayList.
 */

package edu.ncat.cyberbankbackend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Customer {
    // Attributes that every Customer will have
    private String firstName;
    private String lastName;
    private int customerID;
    private LocalDate dob;
    private String address;
    private String phoneNumber;
    private int pin;
    private ArrayList<Account> accounts;

    // Empty values are given to the default constructors
    public Customer(){
        firstName = "";
        lastName = "";
        customerID = 0;
        dob  = LocalDate.now();
        address = "";
        phoneNumber = "";
        pin = 0;
        accounts = new ArrayList<>();
    }

    // Getter and Setter methods

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;

    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName( String lastName){
        this.lastName = lastName;
    }

    public int getCustomerID(){
        return customerID;
    }

    public void setCustomerID(int customerID){
        this.customerID = customerID;
    }

    public LocalDate getDob(){
        return dob;
    }

    public void setDob(LocalDate dob){
        this.dob = dob;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public int getPin(){
        return pin;
    }

    public void setPin(int pin){
        this.pin = pin;
    }

    // Manages the customer's list of accounts
    public int getAccountSize(){
        return accounts.size();
    }

    public int getNumAccounts() {
        return accounts.size();
    }

    public Account getAccount(int index){
        return accounts.get(index);
    }

    public void setAccount(int index, Account Account) {
        accounts.set(index, Account);
    }


    public void addAccount(Account Account) {
        accounts.add(Account);
    }


    public Account removeAccount(int index) {
        return accounts.remove(index);
    }

    // Saves data back into the file in the same format
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        StringBuilder builder = new StringBuilder();

        // First line: basic info
        builder.append(firstName).append("#")
                .append(lastName).append("#")
                .append(customerID).append("#")
                .append(dob.format(formatter)).append("#").append(address).append("#")
                .append(phoneNumber).append("#")
                .append(pin).append("#")
                .append(accounts.size());

        // Append each account
        for (Account account : accounts) {
            builder.append("\n").append(account.toString());
        }

        return builder.toString();
    }




}

