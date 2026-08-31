package bank.core;

import bank.model.*;
import bank.payments.PaymentInterface;
import bank.payments.TxType;
import bank.security.AccountLockedException;
import bank.security.AccountSecurity;

import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class BankApp {

    public static void main(String[] args) {

        Map<String, BankAccount> accounts = new ConcurrentHashMap<>();

        Customer customer1 = new Customer("Arun Kumar", "123456789012");
        SavingsAccount sa = new SavingsAccount("ACC1001", 5000.00, customer1);

        Customer customer2 = new Customer("Bala", "987654321098");
        CorporateAccount ca = new CorporateAccount("ACC2001", 200000.00, customer2);

        accounts.put(sa.getAccountId(), sa);
        accounts.put(ca.getAccountId(), ca);

        PaymentInterface payment = new PaymentInterface() {};

        System.out.println("---- Transaction Routing ----");
        payment.transferFunds(sa, ca, 2000, TxType.NEFT);
        payment.transferFunds(ca, sa, 50000, TxType.RTGS);

        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("TXN001", 2000, false, sa));
        transactions.add(new Transaction("TXN002", 150000, true, ca));
        transactions.add(new Transaction("TXN003", 500, false, sa));

        System.out.println("---- Fraud Detection via Streams ----");
        transactions.stream()
                .filter(Transaction::isFraud)
                .forEach(System.out::println);

        System.out.println("---- Labeled Break for Fraud Pattern Detection ----");
        FraudDetectionService.detectPattern(transactions);

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Runnable task = () -> {
            sa.deposit(1000);
            System.out.println(
                    Thread.currentThread().getName() + " deposited amount."
            );
        };

        executor.submit(task);
        executor.submit(task);
        executor.shutdown();

        TreeSet<Customer> sortedCustomers =
                new TreeSet<>(Comparator.comparing(Customer::name));

        sortedCustomers.add(customer1);
        sortedCustomers.add(customer2);

        System.out.println("---- Customers sorted by name ----");
        sortedCustomers.forEach(System.out::println);

        System.out.println("---- Asynchronous Loan Approval Workflow ----");

        try {
            LoanService.asyncLoanApproval(customer1).get();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        System.out.println("---- Generating Daily Report ----");

        try {
            TransactionUtil.generateDailyReport(transactions);
            System.out.println("Daily report generated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("---- Account Security and Locking ----");

        AccountSecurity security = new AccountSecurity();

        try {
            security.enterPin("1234");
            security.enterPin("5678");
            security.enterPin("9012");
        } catch (AccountLockedException e) {
            System.out.println(e.getMessage());
        }
    }
}