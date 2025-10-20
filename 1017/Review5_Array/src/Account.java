public class Account {
    // 成員變數（屬性）
    private String accountNumber; // 帳號
    private String ownerName;     // 帳戶擁有者
    private double balance;       // 餘額

    // 🔹 建構子（有三個參數）
    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("❌ 初始金額不能為負數，已設為 0！");
            this.balance = 0;
        }
    }

    // 🔹 無參數建構子（預設值）
    public Account() {
        this.accountNumber = "000000";
        this.ownerName = "Unknown";
        this.balance = 0.0;
    }

    // Getter（讀取屬性的方法）
    public String getAccountNumber() {
        return accountNumber;
    }


    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    // Setter（設定屬性的方法）
    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    // 🔹 存款方法
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ 存款金額必須大於 0！");
            return;
        }
        balance += amount;
        System.out.printf("✅ 存款成功！帳號：%s，餘額：%.2f%n", accountNumber, balance);
    }

    // 🔹 提款方法
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ 提款金額必須大於 0！");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ 餘額不足，提款失敗！");
            return;
        }
        balance -= amount;
        System.out.printf("✅ 提款成功！帳號：%s，餘額：%.2f%n", accountNumber, balance);
    }

    // 🔹 顯示帳戶資訊的方法
    public void displayInfo() {
        System.out.printf("帳號：%s，姓名：%s，餘額：%.2f%n", accountNumber, ownerName, balance);
    }
}
