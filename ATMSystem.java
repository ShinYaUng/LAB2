import java.util.Scanner;

public class ATMSystem {
    public static final int MAX_ACCOUNTS = 5;
    public static final double MAX_BALANCE = 1_000_000;
    public static Account[] accounts = new Account[MAX_ACCOUNTS];
    private static int accountCount = 0;
    private static Manager admin = null;
    private static double btcRate = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Set the BTC exchange rate
        System.out.print("Please enter the BTC exchange rate (THB per BTC): ");
        btcRate = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline

        // Set up the admin account
        if (admin == null) {
            System.out.println("\n===============================");
            System.out.println("    Admin Account Setup       ");
            System.out.println("===============================");
            System.out.print("Enter Citizen ID: ");
            String citizenId = scanner.nextLine();

            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter Gender: ");
            String gender = scanner.nextLine();

            System.out.print("Enter Admin Login ID: ");
            String loginId = scanner.nextLine();

            System.out.print("Enter Admin Password: ");
            String password = scanner.nextLine();

            admin = new Manager(citizenId, fullName, gender, loginId, password);
            System.out.println("Admin account has been set up successfully.\n");
        }

        // Admin login
        System.out.println("\n--- Admin Login Required ---");
        while (true) {
            System.out.print("Enter Admin Login ID: ");
            String loginId = scanner.nextLine();

            System.out.print("Enter Admin Password: ");
            String password = scanner.nextLine();

            if (admin != null && admin.getLoginId().equals(loginId) && admin.login(password)) {
                System.out.println("Admin login successful.\n");
                break;
            } else {
                System.out.println("Invalid Admin Login ID or Password. Please try again.\n");
            }
        }

        // Step 1: Add user accounts
        System.out.print("Enter the number of accounts (max " + MAX_ACCOUNTS + "): ");
        int numberOfAccounts = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        if (numberOfAccounts > MAX_ACCOUNTS) {
            System.out.println("You cannot enter more than " + MAX_ACCOUNTS + " accounts.\n");
            return;
        }

        // Step 2: Add user account details
        for (int i = 0; i < numberOfAccounts; i++) {
            System.out.println("\n===============================");
            System.out.println("    Account " + (i + 1) + " Setup   ");
            System.out.println("===============================");

            System.out.print("Enter Citizen ID: ");
            String citizenId = scanner.nextLine();

            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter Gender: ");
            String gender = scanner.nextLine();

            System.out.print("Account Login ID: ");
            String loginId = scanner.nextLine();

            System.out.print("Account Password: ");
            String password = scanner.nextLine();

            System.out.print("Initial Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // Consume the newline

            accounts[accountCount++] = new Account(citizenId, fullName, gender, loginId, password, balance);
        }

        // Step 3: ATM operations
        while (true) {
            boolean loggedIn = false;
            Account currentAccount = null;

            // Login Screen
            System.out.println("\n===============================");
            System.out.println("   ATM ComputerThanyaburi Bank ");
            System.out.println("===============================");
            System.out.print("Account Login ID: ");
            String inputAccountId = scanner.nextLine();
            System.out.print("Account Password: ");
            String inputPassword = scanner.nextLine();

            for (Account account : accounts) {
                if (account != null && account.getLoginId().equals(inputAccountId) && account.login(inputPassword)) {
                    loggedIn = true;
                    currentAccount = account;
                    break;
                }
            }

            if (!loggedIn) {
                System.out.println("Invalid Account ID or Password. Access Denied.\n");
                continue;
            }

            // Step 4: Service Menu
            while (true) {
                System.out.println("\n===============================");
                System.out.println("   ATM ComputerThanyaburi Bank ");
                System.out.println("   Account ID: " + currentAccount.getLoginId());
                System.out.println("===============================");
                System.out.println("Service Menu");
                System.out.println("1. Check Balance");
                System.out.println("2. Withdraw Money");
                System.out.println("3. Deposit Money");
                System.out.println("4. Transfer Money");
                System.out.println("5. Logout");
                System.out.print("Choose: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline

                switch (choice) {
                    case 1:
                        currentAccount.checkBalance();
                        break;
                    case 2:
                        System.out.println("Choose currency type for withdrawal:");
                        System.out.println("1. THB");
                        System.out.println("2. BTC");
                        System.out.print("Choose: ");
                        int withdrawChoice = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline
                        if (withdrawChoice == 1) {
                            System.out.print("Please enter the amount to withdraw (THB): ");
                            double withdrawAmount = scanner.nextDouble();
                            scanner.nextLine(); // Consume the newline
                            currentAccount.withdraw(withdrawAmount);
                        } else if (withdrawChoice == 2) {
                            System.out.print("Please enter the amount to withdraw (BTC): ");
                            double btcWithdraw = scanner.nextDouble();
                            scanner.nextLine(); // Consume the newline
                            currentAccount.withdrawBTC(btcWithdraw);
                        } else {
                            System.out.println("Invalid choice\n");
                        }
                        break;
                    case 3:
                        System.out.println("Choose currency type for deposit:");
                        System.out.println("1. THB");
                        System.out.println("2. BTC");
                        System.out.print("Choose: ");
                        int depositChoice = scanner.nextInt();
                        scanner.nextLine(); // Consume the newline
                        if (depositChoice == 1) {
                            System.out.print("Please enter the amount to deposit (THB): ");
                            double depositAmount = scanner.nextDouble();
                            scanner.nextLine(); // Consume the newline
                            currentAccount.deposit(depositAmount);
                        } else if (depositChoice == 2) {
                            System.out.print("Please enter the amount to deposit (BTC): ");
                            double btcDeposit = scanner.nextDouble();
                            scanner.nextLine(); // Consume the newline
                            currentAccount.depositBTC(btcDeposit);
                        } else {
                            System.out.println("Invalid choice\n");
                        }
                        break;
                    case 4:
                        System.out.print("Please enter the target account ID: ");
                        String targetAccountId = scanner.nextLine();
                        System.out.print("Please enter the amount to transfer (THB): ");
                        double transferAmount = scanner.nextDouble();
                        scanner.nextLine(); // Consume the newline
                        currentAccount.transfer(targetAccountId, transferAmount);
                        break;
                    case 5:
                        System.out.println("Returning to login screen...\n");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.\n");
                        break;
                }

                if (choice == 5) {
                    break;
                }
            }
        }
    }

    public static double getBtcRate() {
        return btcRate;
    }
}
