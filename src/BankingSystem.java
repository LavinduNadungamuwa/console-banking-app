import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] accNumbers = new String[20];
        String[] accNames = new String[20];
        String[] accTypes = new String[20];
        double[] accBalances = new double[20];
        double[] loanAmounts = new double[20];
        String[] loanDescriptions = new String[20];

        int accountCount = 0;
        int choice = 0;

        while (choice != 8) {
            System.out.println("Console Banking Application\n");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Apply for Loan");
            System.out.println("6. View Loan Details");
            System.out.println("7. Transfer Funds");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1:
                    accountCount = createAccount(scan, accNumbers, accNames, accTypes, accBalances, loanAmounts, loanDescriptions, accountCount);
                    break;
                case 2:
                    System.out.println("deposit");
                    break;
                case 3:
                    System.out.println("withdraw");
                    break;
                case 4:
                    System.out.println("check balance");
                    break;
                case 5:
                    System.out.println("apply loan");
                    break;
                case 6:
                    System.out.println("loan details");
                    break;
                case 7:
                    System.out.println("transfer funds");
                    break;
                case 8:
                    System.out.println("Thank you for using the application!");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
            System.out.println();     //space before re-run.
        }
    }

    //method 1: Create account
    public static int createAccount(Scanner scan, String[] accNumbers, String[] accNames, String[] accTypes, double[] accBalances,
                                    double[] loanAmounts, String[] loanDescriptions, int accountCount) {
        System.out.println("Create Account");
        System.out.print("Enter Account Holder Name: ");
        String name = scan.next();                              //user's input'

        System.out.print("Enter Account Number: ");
        String accNo = scan.next();                              //user's input

        // Check if account exists
        boolean exists = false;
        for (int i = 0; i < accountCount; i++) {
            if (accNumbers[i].equals(accNo)) {
                exists = true;
                break;
            }
        }

        if (exists) {
            System.out.println("Account number already exists!");
            return accountCount;
        }

        System.out.println("Select Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Wanitha Wasana");
        System.out.print("Enter your choice: ");
        int accTypeChoice = scan.nextInt();


        String type;
        if (accTypeChoice == 1) {
            type = "Savings";
        } else if (accTypeChoice == 2) {
            type = "Current";
        } else if (accTypeChoice == 3) {
            type = "Wanitha Wasana";
        } else {
            System.out.println("Invalid choice!");
            return -1;
        }


        System.out.print("Enter Initial Deposit: ");
        double balance = scan.nextDouble();                 //initial deposit amount

        accNumbers[accountCount] = accNo;
        accNames[accountCount] = name;
        accTypes[accountCount] = type;
        accBalances[accountCount] = balance;
        loanAmounts[accountCount] = 0;
        loanDescriptions[accountCount] = "";

        System.out.println("Account created successfully!");

        return accountCount + 1;                    //returns an int value, assigned to accountCount
    }
}
