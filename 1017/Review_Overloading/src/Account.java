

import java.util.Scanner;

public class Account {
    // 帳戶號碼
    private String accountNumber;

    // 帳戶餘額
    private double balance;

    /**
     * 建構子1：同時設定帳號與初始金額
     * @param accountNumber 帳號
     * @param initialBalance 初始餘額
     */
    public Account(String accountNumber, double initialBalance) {
        this.setAccountNumber(accountNumber);
        try {
            this.setBalance(initialBalance);
        } catch (IllegalArgumentException e) {
            System.out.println("初始餘額錯誤：" + e.getMessage() + "。將餘額設為 0。");
            this.balance = 0.0;
        }
    }


    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }


    public Account() {
        this.accountNumber = "000000";
        this.balance = 0.0;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("餘額不得為負數");
        }
        this.balance = balance;
    }


    // 1存入台幣
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("存款金額必須為正數");
        }
        balance += amount;
    }

    // 2存入外幣
    public void deposit(double amount, String currency) {
        double exchangeRate = 1.0;

        switch (currency.toUpperCase()) {
            case "USD":
                exchangeRate = 30.0; // 假設 1 USD = 30 TWD
                break;
            case "EUR":
                exchangeRate = 35.0; // 假設 1 EUR = 35 TWD
                break;
            case "JPY":
                exchangeRate = 0.25; // 假設 1 JPY = 0.25 TWD
                break;
            case "TWD":
                exchangeRate = 1.0;
                break;
            default:
                throw new IllegalArgumentException("不支援的貨幣，請使用 TWD、USD、EUR 或 JPY");
        }

        double amountInTWD = amount * exchangeRate;
        this.deposit(amountInTWD);
    }

    // 3 一次存入多筆金額
    public void deposit(double... amounts) {
        for (double amount : amounts) {
            if (amount <= 0) {
                throw new IllegalArgumentException("存款金額必須為正數");
            }
            balance += amount;
        }
    }
}



