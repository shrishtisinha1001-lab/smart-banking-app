
package com.springproject.ui;

import com.springproject.model.BankAccount;
import com.springproject.service.BankService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

@Component
public class BankingConsole {

    private final BankService bankService;

    //SPRING CALLS THE CONSTRUCTOR AUTOMATICALLY
    public BankingConsole(BankService bankService) {
        this.bankService = bankService;
    }

    public void start() {

        // Code to start the banking console application
        var scanner = new Scanner(System.in);

        while (true) {

            System.out.println("""
                    
                    ============================================================
                    SMART BANKING APPLICATION
                    ============================================================
                    
                    Choose the option
                    1. Create Account
                    2. Deposit Money
                    3. Withdraw Money
                    4. Check Balance
                    5. View All Accounts
                    6. Exit
                    """);

            System.out.println("Enter your choice: ");
            String choice = scanner.nextLine();

            try {

                switch (choice) {

                    case "1" -> {
                        System.out.println("Enter account number: ");
                        String accountNumber = scanner.nextLine();

                        System.out.println("Enter account holder name: ");
                        String accountHolderName = scanner.nextLine();

                        System.out.println("Enter account holder email: ");
                        String accountHolderEmail = scanner.nextLine();

                        System.out.println("Enter initial balance: ");
                        BigDecimal initialBalance =
                                new BigDecimal(scanner.nextLine());

                        System.out.println("Creating account...");
                        Thread.sleep(5000);

                        bankService.createAccount(
                                accountNumber,
                                accountHolderName,
                                accountHolderEmail,
                                initialBalance
                        );

                        System.out.println("Done....");
                    }

                    case "2" -> {
                        System.out.println("Enter account number: ");
                        String accountNumber = scanner.nextLine();

                        System.out.println("Enter amount to deposit: ");
                        BigDecimal amount =
                                new BigDecimal(scanner.nextLine());

                        System.out.println("Depositing money...");
                        Thread.sleep(5000);

                        bankService.deposit(accountNumber, amount);

                        System.out.println("Done....");
                    }

                    case "3" -> {
                        System.out.println("Enter account number: ");
                        String accountNumber = scanner.nextLine();

                        System.out.println("Enter amount to withdraw: ");
                        BigDecimal amount =
                                new BigDecimal(scanner.nextLine());

                        System.out.println("Withdrawing money...");
                        Thread.sleep(5000);

                        bankService.withdraw(accountNumber, amount);

                        System.out.println("Done....");
                    }

                    case "4" -> {
                        System.out.println("Enter account number: ");
                        String accountNumber = scanner.nextLine();

                        System.out.println("Checking balance...");
                        Thread.sleep(5000);

                        BigDecimal balance =
                                bankService.checkBalance(accountNumber);

                        System.out.println(
                                "Balance for account number "
                                        + accountNumber + ": " + balance
                        );
                    }

                    case "5" -> {
                        List<BankAccount> allAccounts =
                                bankService.getAllAccounts();

                        allAccounts.forEach(System.out::println);
                    }

                    case "6" -> {
                        System.out.println("Thank you for using Smart Banking Application!");
                        return;
                    }

                    default -> {
                        System.out.println(
                                "Invalid choice. Please try again."
                        );
                    }
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Operation was interrupted.");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
