package Homework;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Task4BankAccountHub {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.openAccount(new StandardAccount("UA-01", "Ірина", 5050.0));
        bank.openAccount(new SavingsAccounts("UA-02", "Ірина", 3000.0));
        bank.openAccount(new StandardAccount("UA-03", "Богдан", 2000.0));
        bank.openAccount(new StandardAccount("UA-04", "Олег", 0.0));

        System.out.println("Переказ 1 (UA-01 -> UA-03, 1000.0): " + bank.transfer("UA-01", "UA-03", 1000.0));
        System.out.println("Переказ 2 (UA-02 -> UA-03, 2500.0): " + bank.transfer("UA-02", "UA-03", 2500.0));
        System.out.println("Переказ 3 (UA-02 -> UA-01, 1500.0): " + bank.transfer("UA-02", "UA-01", 1500.0));

        System.out.println("Закрито порожніх рахунків: " + bank.closeZeroBalanceAccounts());
        System.out.println("Лічильники операцій: " + bank.getTxCountsCopy());
        System.out.println("Баланс по власниках: " + bank.getBalanceByOwner());
    }
}

abstract class Account {
    private String iban;
    private String owner;
    protected double balance;

    public Account(String iban, String owner, double initialBalance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getIban() { return iban; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
    public abstract String getAccountType();
}

class StandardAccount extends Account {
    public StandardAccount(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        double total = amount * 1.01;
        if (amount > 0 && balance >= total) {
            balance -= total;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() { return "Standard"; }
}

class SavingsAccounts extends Account {
    public SavingsAccounts(String iban, String owner, double initialBalance) {
        super(iban, owner, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= 1000.0) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String getAccountType() { return "Savings"; }
}

class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();
    private HashMap<String, Integer> txCountByIban = new HashMap<>();

    public boolean openAccount(Account acc) {
        if (acc == null || accounts.containsKey(acc.getIban())) return false;
        accounts.put(acc.getIban(), acc);
        txCountByIban.put(acc.getIban(), 0);
        return true;
    }

    public boolean transfer(String fromIban, String toIban, double amount) {
        if (fromIban == null || toIban == null || fromIban.equals(toIban)) return false;
        Account from = accounts.get(fromIban);
        Account to = accounts.get(toIban);
        if (from == null || to == null) return false;

        if (from.withdraw(amount)) {
            to.deposit(amount);
            txCountByIban.put(fromIban, txCountByIban.getOrDefault(fromIban, 0) + 1);
            txCountByIban.put(toIban, txCountByIban.getOrDefault(toIban, 0) + 1);
            return true;
        }
        return false;
    }

    public int closeZeroBalanceAccounts() {
        int closed = 0;
        Iterator<Map.Entry<String, Account>> it = accounts.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Account> entry = it.next();
            if (entry.getValue().getBalance() == 0.0) {
                txCountByIban.remove(entry.getKey());
                it.remove();
                closed++;
            }
        }
        return closed;
    }

    public HashMap<String, Double> getBalanceByOwner() {
        HashMap<String, Double> res = new HashMap<>();
        for (Account acc : accounts.values()) {
            res.put(acc.getOwner(), res.getOrDefault(acc.getOwner(), 0.0) + acc.getBalance());
        }
        return res;
    }

    public HashMap<String, Integer> getTxCountsCopy() {
        return new HashMap<>(txCountByIban);
    }
}
