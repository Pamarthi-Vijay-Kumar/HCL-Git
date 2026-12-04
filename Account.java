
abstract class Account {
    private int accountNumber;
    private String name;
    protected double balance;

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }
//Hello
    public double getBalance() {
        return balance;
    }

    abstract void deposit(double amount);

    abstract void withdraw(double amount);

    public static void main(String[] args) {

        Account a1 = new SavingsAccount(1001, "Vijay", 10000);
        Account a2 = new SavingsAccount(1002, "Dhanush", 20000);

        System.out.println("Account Details");
        System.out.println("Name: " + a1.getName());
        System.out.println("Account Number: " + a1.getAccountNumber());
        System.out.println("Balance: " + a1.getBalance());

        a1.deposit(5000);
        System.out.println("After Deposit: " + a1.getBalance());

        a1.withdraw(2000);
        System.out.println("After Withdrawal: " + a1.getBalance());

        System.out.println("----------------------");

        System.out.println("Name: " + a2.getName());
        System.out.println("Account Number: " + a2.getAccountNumber());
        System.out.println("Balance: " + a2.getBalance());

        a2.deposit(3000);
        System.out.println("After Deposit: " + a2.getBalance());

        a2.withdraw(5000);
        System.out.println("After Withdrawal: " + a2.getBalance());
        a1.balance +=100;
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, String name, double balance) {
        this.setAccountNumber(accountNumber);
        this.setName(name);
        this.balance = balance;
    }

    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
