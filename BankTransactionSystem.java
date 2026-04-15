import java.util.*;

// Transaction class
class Transaction {
    String type;
    double amount;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public String toString() {
        return type + " : ₹" + amount;
    }
}

// Bank Account class
class BankAccount {
    int accNo;
    String name;
    double balance;

    List<Transaction> history = new ArrayList<>();
    Stack<Transaction> undoStack = new Stack<>();

    BankAccount(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        Transaction t = new Transaction("Deposit", amount);
        history.add(t);
        undoStack.push(t);
        System.out.println("Deposited ₹" + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
        Transaction t = new Transaction("Withdraw", amount);
        history.add(t);
        undoStack.push(t);
        System.out.println("Withdrawn ₹" + amount);
    }

    void undoLastTransaction() {
        if (undoStack.isEmpty()) {
            System.out.println("No transaction to undo");
            return;
        }

        Transaction last = undoStack.pop();

        if (last.type.equals("Deposit")) {
            balance -= last.amount;
            System.out.println("Undo Deposit of ₹" + last.amount);
        } else {
            balance += last.amount;
            System.out.println("Undo Withdraw of ₹" + last.amount);
        }
    }

    void showHistory() {
        System.out.println("\nTransaction History:");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    void showBalance() {
        System.out.println("Balance: ₹" + balance);
    }
}

// Loan Request class
class LoanRequest {
    int accNo;
    double amount;

    LoanRequest(int accNo, double amount) {
        this.accNo = accNo;
        this.amount = amount;
    }
}

// Bank System class
class BankSystem {
    Map<Integer, BankAccount> accounts = new HashMap<>();
    Queue<LoanRequest> loanQueue = new LinkedList<>();

    void createAccount(int accNo, String name, double balance) {
        accounts.put(accNo, new BankAccount(accNo, name, balance));
        System.out.println("Account created for " + name);
    }

    BankAccount getAccount(int accNo) {
        return accounts.get(accNo);
    }

    void requestLoan(int accNo, double amount) {
        loanQueue.add(new LoanRequest(accNo, amount));
        System.out.println("Loan request added for ₹" + amount);
    }

    void processLoan() {
        if (loanQueue.isEmpty()) {
            System.out.println("No loan requests");
            return;
        }

        LoanRequest req = loanQueue.poll();
        System.out.println("Processing loan for Account " + req.accNo + " Amount: ₹" + req.amount);
    }
}

// Main class
public class BankApp {
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();

        // Create account
        bank.createAccount(101, "Ankit", 5000);

        BankAccount acc = bank.getAccount(101);

        // Transactions
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.showBalance();

        // Undo last transaction
        acc.undoLastTransaction();
        acc.showBalance();

        // Show history
        acc.showHistory();

        // Loan requests
        bank.requestLoan(101, 50000);
        bank.requestLoan(101, 20000);

        bank.processLoan();
        bank.processLoan();
    }
}
