public class Account extends Person implements ATMAction {
    private String loginId;
    private String password;
    private double balance;

    public Account(String citizenId, String fullName, String gender, String loginId, String password, double balance) {
        super(citizenId, fullName, gender);
        this.loginId = loginId;
        this.password = password;
        this.balance = balance;
    }

    public String getLoginId() {
        return loginId;
    }

    public double getBalance() {
        return balance;
    }

    public boolean login(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    @Override
    public void checkBalance() {
        double btcBalance = balance / ATMSystem.getBtcRate();
        System.out.println("\n===============================");
        System.out.println("        Account Balance         ");
        System.out.println("===============================");
        System.out.printf("Balance (THB): %.2f\n", balance);
        System.out.printf("Balance (BTC): %.6f\n", btcBalance);
        System.out.println("===============================\n");
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("\n===============================");
            System.out.println("      Withdrawal Successful     ");
            System.out.println("===============================");
            System.out.printf("Amount withdrawn (THB): %.2f\n", amount);
            System.out.println("===============================\n");
            return true;
        }
        System.out.println("\n===============================");
        System.out.println("     Withdrawal Failed!        ");
        System.out.println("===============================");
        System.out.println("Error: Insufficient balance or invalid amount.");
        System.out.println("===============================\n");
        return false;
    }

    @Override
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("\n===============================");
            System.out.println("      Deposit Successful       ");
            System.out.println("===============================");
            System.out.printf("Amount deposited (THB): %.2f\n", amount);
            System.out.println("===============================\n");
            return true;
        }
        System.out.println("\n===============================");
        System.out.println("     Deposit Failed!           ");
        System.out.println("===============================");
        System.out.println("Error: Invalid deposit amount.");
        System.out.println("===============================\n");
        return false;
    }

    @Override
    public boolean transfer(String targetAccountId, double amount) {
        if (amount <= 0) {
            System.out.println("\n===============================");
            System.out.println("      Transfer Failed!         ");
            System.out.println("===============================");
            System.out.println("Error: Transfer amount must be greater than 0.");
            System.out.println("===============================\n");
            return false;
        }

        if (amount > balance) {
            System.out.println("\n===============================");
            System.out.println("      Transfer Failed!         ");
            System.out.println("===============================");
            System.out.println("Error: Insufficient balance.");
            System.out.println("===============================\n");
            return false;
        }

        Account targetAccount = null;
        for (Account account : ATMSystem.accounts) {
            if (account != null && account.getLoginId().equals(targetAccountId)) {
                targetAccount = account;
                break;
            }
        }

        if (targetAccount == null) {
            System.out.println("\n===============================");
            System.out.println("      Transfer Failed!         ");
            System.out.println("===============================");
            System.out.println("Error: Target account not found.");
            System.out.println("===============================\n");
            return false;
        }

        this.balance -= amount;
        targetAccount.balance += amount;

        System.out.println("\n===============================");
        System.out.println("     Transfer Successful!      ");
        System.out.println("===============================");
        System.out.printf("Transferred (THB): %.2f to Account: %s\n", amount, targetAccountId);
        System.out.println("===============================\n");
        return true;
    }

    public boolean depositBTC(double btcAmount) {
        double thbAmount = btcAmount * ATMSystem.getBtcRate();
        if (btcAmount > 0) {
            balance += thbAmount;
            System.out.println("\n===============================");
            System.out.println("      Deposit Successful       ");
            System.out.println("===============================");
            System.out.printf("Amount deposited (BTC): %.6f\n", btcAmount);
            System.out.printf("Amount in THB: %.2f\n", thbAmount);
            System.out.println("===============================\n");
            return true;
        }
        System.out.println("\n===============================");
        System.out.println("     Deposit Failed!           ");
        System.out.println("===============================");
        System.out.println("Error: Invalid deposit amount.");
        System.out.println("===============================\n");
        return false;
    }

    public boolean withdrawBTC(double btcAmount) {
        double thbAmount = btcAmount * ATMSystem.getBtcRate();
        if (thbAmount > 0 && thbAmount <= balance) {
            balance -= thbAmount;
            System.out.println("\n===============================");
            System.out.println("      Withdrawal Successful     ");
            System.out.println("===============================");
            System.out.printf("Amount withdrawn (BTC): %.6f\n", btcAmount);
            System.out.printf("Amount in THB: %.2f\n", thbAmount);
            System.out.println("===============================\n");
            return true;
        }
        System.out.println("\n===============================");
        System.out.println("     Withdrawal Failed!        ");
        System.out.println("===============================");
        System.out.println("Error: Insufficient balance or invalid amount.");
        System.out.println("===============================\n");
        return false;
    }
}
