package udemy.javaspringboot;

/**
 * Learning Objective: Apply transaction-style thinking by ensuring that a multi-step operation either completes fully or leaves the original state unchanged.
 */
class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    String owner;
    double balance;

    Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }
}

class TransferService {

    static void transfer(
            Account from,
            Account to,
            double amount
    ) throws InsufficientBalanceException {

        // TODO: reject zero or negative amounts
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");

        // TODO: reject transfer when sender does not have enough balance
        if (from.balance < amount)
            throw new InsufficientBalanceException("Insufficient balance");

        // TODO: transfer the amount from sender to receiver
        from.balance = from.balance - amount;
        to.balance = to.balance + amount;

        // Make sure a failed transfer does not leave partial state changes
    }
}

public class Ex19_TransferMoneyAtomically {
    public static void main(String[] args) {
        Account from = new Account("Rahul", 5000);
        Account to = new Account("Param", 3000);
        try {
            System.out.println("Starting the transfer");
            System.out.println("From: " + from.owner + " with balance: " + from.balance);
            System.out.println("To: " + to.owner + " with balance: " + to.balance);
            System.out.println("Transfering 2000");
            TransferService.transfer(from, to, 2000);

            System.out.println("After Transfering");
            System.out.println("From: " + from.owner + " with balance: " + from.balance);
            System.out.println("To: " + to.owner + " with balance: " + to.balance);
            System.out.println("Done with the transfer");
        } catch (InsufficientBalanceException e) {
            throw new RuntimeException(e);
        }
    }
}
