/*
 * Student Name: Samiyah Hopkins
 * Date: September 30, 2025
 * Class / Section: COMP 167 - Section 02
 * Description: This class models the CyberBank system, including customer, account
 *              and transactions. It provides the function to read and save bank data
 *              as well as perform customer authentication.
 */

package edu.ncat.cyberbankbackend;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class CyberBank {
    // The basic bank information
    private String bankName;
    private String address;
    private String phoneNumber;
    private double bankBalance;
    private ArrayList<Customer> customers;

    // Sets the default constructors with empty values
    public CyberBank() {
        bankName = "";
        address = "";
        phoneNumber = "";
        bankBalance = 0.0;
        customers = new ArrayList<>();
    }

    // Creates the getter and setters for each method
    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getBankBalance() {
        return bankBalance;
    }

    public void setBankBalance(double bankBalance) {
        this.bankBalance = bankBalance;
    }

    // Creates the methods that the array list Customer should perform

    public int getCustomerSize() {
        return customers.size();
    }

    public Customer getCustomer(int index) {
        return customers.get(index);
    }

    public void setCustomer(int index, Customer customer) {
        customers.set(index, customer);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Customer removeCustomer(int index) {
        return customers.remove(index);
    }

    // Authenticates customers using their ID and Pin

    public Customer authenticateCustomer(int custId, int pin) {
        for (Customer customer : customers) {
            if (customer.getCustomerID() == custId && customer.getPin() == pin) {
                return customer;
            }
        }
        return null;
    }

    // Reads the data in the file which includes the bank info, customers, accounts and transactions
    public void loadBankData(String inputFileName) {

        try {

            //A scanner is created to read the file
            Scanner scanner = new Scanner(new File(inputFileName));

            // Makes sure that the date is formatted in the correct format
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

                // The bank header information is read and split into appropiate parts
                String[] bankInfo = scanner.nextLine().split("#");
                bankName = bankInfo[0].trim();
                address = bankInfo[1].trim();
                phoneNumber = bankInfo[2].trim();


                // The next line will read the customer data
                while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] customerInfo = line.split("#");

                Customer customer = new Customer();
                customer.setFirstName(customerInfo[0].trim());
                customer.setLastName(customerInfo[1].trim());
                customer.setCustomerID(Integer.parseInt(customerInfo[2].trim()));
                customer.setDob(LocalDate.parse(customerInfo[3].trim(), formatter));
                customer.setAddress(customerInfo[4].trim());
                customer.setPhoneNumber(customerInfo[5].trim());
                customer.setPin(Integer.parseInt(customerInfo[6].trim()));
                int numAccounts = Integer.parseInt(customerInfo[7].trim());

                // Reads the accounts for this customer
                for (int i = 0; i < numAccounts; i++) {
                    if (!scanner.hasNextLine()) break;
                    String[] accountInfo = scanner.nextLine().split("#");


                    Account account = new Account();
                    account.setAccountType(AccountType.valueOf(accountInfo[0].trim()));
                    account.setAccountNumber(accountInfo[1].trim());
                    int numTransactions = Integer.parseInt(accountInfo[3].trim());

                    double balance = 0;

                    // Reads transactions for this customer
                    for (int j = 0; j < numTransactions; j++) {
                        if (!scanner.hasNextLine()) break;
                        String[] transInfo = scanner.nextLine().split("#");


                        Transaction transaction = new Transaction();
                        transaction.setTransactionType(TransactionType.valueOf(transInfo[0].trim()));
                        transaction.setDate(LocalDate.parse(transInfo[1].trim(), formatter));
                        transaction.setAmount(Double.parseDouble(transInfo[2].trim()));
                        transaction.setDescription(transInfo[3].trim());

                        // Updates the balance dependent on  the transaction type
                        account.addTransaction(transaction);
                        balance += transaction.getAmount();
                    }

                    account.setBalance(balance);
                    customer.addAccount(account);
                }

                customers.add(customer);
            }


            scanner.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    // Saves the current state of the bank data to a file
    public void saveBankData(String inputFileName) {
        try (PrintWriter writer = new PrintWriter(new File(inputFileName))) {
            writer.print(this.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Converts the Bank object into a formatted string for saving
    public String toString() {

        StringBuilder builder = new StringBuilder();
        builder.append(bankName).append("#").append(address).append("#").append(phoneNumber);

        for (Customer customer : customers) {
            builder.append("\n").append(customer.toString());
        }

        return builder.toString();

    }
}

