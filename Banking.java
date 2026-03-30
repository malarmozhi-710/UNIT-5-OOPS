import java.util.Scanner;

abstract class Account {
    private String accountNumber;
    protected double balance;

    public Account(String accNo, double balance) {
        this.accountNumber = accNo;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void calculateInterest();

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

class SavingsAccount extends Account {

    public SavingsAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.05;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}

class CurrentAccount extends Account {

    public CurrentAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("No interest for Current Account");
    }
}

class Customer {
    private String name;
    private Account account;

    public Customer(String name, Account account) {
        this.name = name;
        this.account = account;
    }

    public Account getAccount() {
        return account;
    }

    public String getName() {
        return name;
    }
}

class BankService {

    public void showDetails(Customer c) {
        System.out.println("\nCustomer: " + c.getName());
        System.out.println("Account No: " + c.getAccount().getAccountNumber());
        System.out.println("Balance: " + c.getAccount().getBalance());
    }
}

public class Banking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.println("Select Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");

        int type = sc.nextInt();

        System.out.print("Enter Account Number: ");
        String accNo = sc.next();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account acc;

        if (type == 1) {
            acc = new SavingsAccount(accNo, balance);
        } else {
            acc = new CurrentAccount(accNo, balance);
        }

        Customer customer = new Customer(name, acc);
        BankService service = new BankService();

        int choice;

        do {
            System.out.println("\nBanking Menu");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Add Interest");
            System.out.println("4. Show Details");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    customer.getAccount().deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double wd = sc.nextDouble();
                    customer.getAccount().withdraw(wd);
                    break;

                case 3:
                    customer.getAccount().calculateInterest();
                    break;

                case 4:
                    service.showDetails(customer);
                    break;

                case 5:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}