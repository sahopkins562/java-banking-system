package edu.ncat.cyberbankbackend;

import edu.ncat.cyberbankbackend.CyberBank;
import java.io.File;

public class MainTest {
    public static void main(String[] args) {
        // Create CyberBank instance
        CyberBank bank = new CyberBank();

        // Use your IntelliJ file
        String bankInputFile = "src/bankingFIleOld.txt"; // adjust path if needed

        // Load data
        bank.loadBankData(bankInputFile);
        System.out.println("Bank data loaded successfully!");

        // Print bank info to check
        System.out.println(bank.toString());

        // Save to a new file
        String outputFile = "src/bankingFileOutput.txt";
        bank.saveBankData(outputFile);
        System.out.println("Bank data saved to: " + outputFile);
    }
}



