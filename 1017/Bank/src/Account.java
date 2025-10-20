import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 建立兩個帳戶
        Account account1 = new Account("A001", 5000);
        Account account2 = new Account("A002", 10000);

        int choice;

        do {
            System.out.println("===============================");
            System.out.println("🏦 歡迎使用 Bank 系統");
            System.out.println("1. 查詢帳戶餘額");
            System.out.println("2. 存款（台幣）");
            System.out.println("3. 存款（外幣）");
            System.out.println("4. 多筆金額存款");
            System.out.println("5. 離開系統");
            System.out.println("===============================");
            System.out.print("請輸入選項：");

            choice = scanner.nextInt();

            switch (choice) {
                case 1: // 查詢餘額
                    System.out.println("請輸入帳號 (A001 / A002)：");
                    String accNum = scanner.next();
                    Account acc = getAccount(accNum, account1, account2);
                    if (acc != null) {
                        System.out.printf("帳號：%s，餘額：%.2f%n", acc.getAccountNumber(), acc.getBalance());
                    } else {
                        System.out.println("查無此帳號！");
                    }
                    break;

                case 2: // 存款（台幣）
                    System.out.println("請輸入帳號 (A001 / A002)：");
                    accNum = scanner.next();
                    acc = getAccount(accNum, account1, account2);
                    if (acc != null) {
                        System.out.print("請輸入存款金額（台幣）：");
                        double amount = scanner.nextDouble();
                        try {
                            acc.deposit(amount);
                            System.out.printf("✅ 存款成功！目前餘額：%.2f%n", acc.getBalance());
                        } catch (IllegalArgumentException e) {
                            System.out.println("❌ 存款失敗：" + e.getMessage());
                        }
                    } else {
                        System.out.println("查無此帳號！");
                    }
                    break;

                case 3: // 存款（外幣）
                    System.out.println("請輸入帳號 (A001 / A002)：");
                    accNum = scanner.next();
                    acc = getAccount(accNum, account1, account2);
                    if (acc != null) {
                        System.out.print("請輸入存款金額：");
                        double amount = scanner.nextDouble();
                        System.out.print("請輸入幣別 (USD / EUR / JPY)：");
                        String currency = scanner.next();
                        try {
                            acc.deposit(amount, currency);
                            System.out.printf("✅ 存款成功！目前餘額：%.2f%n", acc.getBalance());
                        } catch (IllegalArgumentException e) {
                            System.out.println("❌ 存款失敗：" + e.getMessage());
                        }
                    } else {
                        System.out.println("查無此帳號！");
                    }
                    break;

                case 4: // 多筆金額存款
                    System.out.println("請輸入帳號 (A001 / A002)：");
                    accNum = scanner.next();
                    acc = getAccount(accNum, account1, account2);
                    if (acc != null) {
                        System.out.print("請輸入要存入的金額數量（例如 3）：");
                        int count = scanner.nextInt();
                        double[] amounts = new double[count];
                        for (int i = 0; i < count; i++) {
                            System.out.print("第 " + (i + 1) + " 筆金額：");
                            amounts[i] = scanner.nextDouble();
                        }
                        try {
                            acc.deposit(amounts);
                            System.out.printf("✅ 多筆存款成功！目前餘額：%.2f%n", acc.getBalance());
                        } catch (IllegalArgumentException e) {
                            System.out.println("❌ 存款失敗：" + e.getMessage());
                        }
                    } else {
                        System.out.println("查無此帳號！");
                    }
                    break;

                case 5:
                    System.out.println("👋 感謝使用，再見！");
                    break;

                default:
                    System.out.println("❌ 無效選項，請重新輸入！");
            }

            System.out.println();

        } while (choice != 5);

        scanner.close();
    }

    // 小工具方法：根據帳號找帳戶
    private static Account getAccount(String accNum, Account a1, Account a2) {
        if (accNum.equalsIgnoreCase(a1.getAccountNumber())) return a1;
        if (accNum.equalsIgnoreCase(a2.getAccountNumber())) return a2;
        return null;
    }
}

