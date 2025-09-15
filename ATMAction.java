public interface ATMAction {
    void checkBalance();
    boolean withdraw(double amount);
    boolean deposit(double amount);
    boolean transfer(String targetAccountId, double amount);
}
