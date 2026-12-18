package udemy.javaspringboot;

class BankAccount {
    private final String owner;
    private double balance;

    /*
    * The constructor takes an owner and an initialBalance.
    * Throw an IllegalArgumentException if the owner is null or blank, or if the initial balance is negative.
    * */
    BankAccount(String owner, double initialBalance) {
        // TODO: validate owner and initialBalance
        if (owner == null || owner.isBlank())
        //if (owner == null || owner.length() == 0)
            throw new IllegalArgumentException("Incorrect Owner name.");
        if ( initialBalance <= 0)
            throw new IllegalArgumentException("Initial Balance is zero or negative.");
        this.owner = owner;
        this.balance = initialBalance;
    }

    /**
     * deposit(double amount) adds money. Throw an IllegalArgumentException if the amount is zero or negative.
     * */
    void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount is zero or negative");
        this.balance += amount;
    }

    /**
     * withdraw(double amount) removes money. Throw an IllegalArgumentException if the amount is zero or negative, or larger than the current balance.
     * @param amount
     */
    void withdraw(double amount) {
        if (amount <= 0 || amount > this.balance)
            throw new IllegalArgumentException("Amount is zero or negative or insufficient balance");
        this.balance -= amount;
    }

    String getOwner() {
        return owner;
    }

    double getBalance() {
        return balance;
    }
}

public class Ex3_BankAccountEncapsulation {
    public static void main(String[] args) {
        BankAccount b = new BankAccount("Sandeep", 5000.50);
        System.out.println("Account Holder: " + b.getOwner());
        System.out.println("Account Balance: " + b.getBalance()) ;
        b.deposit(2.5);
        System.out.println("Account Balance after deposit: " + b.getBalance()) ;
        b.withdraw(10.0);
        System.out.println("Account Balance after withdraw: " + b.getBalance()) ;

        //b.deposit(-9);
        //b.withdraw(800000.50);

        BankAccount b2 = new BankAccount(" ", 10); // In this case owner.length == 0 will fail to address the string as blank.
    }
}
