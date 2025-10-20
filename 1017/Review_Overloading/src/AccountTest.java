//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.




public class AccountTest {
    public static void main(String[] args) {
        // 建立兩個帳戶
        Account account1 = new Account("A001", 2000);
        Account account2 = new Account("A002", 5000);

        // ===== 測試一：單一外幣存款 =====
        try {
            account1.deposit(100, "usd"); // 存入 100 美元
            System.out.printf("帳號: %s 存款後餘額: %.2f%n",
                    account1.getAccountNumber(), account1.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("存款失敗：" + e.getMessage());
        }

        // ===== 測試二：多筆金額存款 =====
        try {
            account2.deposit(1000, 2000, 5000); // 一次存入三筆
            System.out.printf("帳號: %s 存款後餘額: %.2f%n",
                    account2.getAccountNumber(), account2.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("存款失敗：" + e.getMessage());
        }
    }
}