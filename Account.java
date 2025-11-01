public class Account {
    private int id;
    private Customer customer;
    private double balance=0.0;

    public Account(Customer customer, int id, double balance) {
        this.customer = customer;
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return customer.toString() + " balance=$" + String.format("%.2f", balance);
    }

    public Account deposit(double amount) {
        balance += amount;
        return this;
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public Account withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("amount withdrawn exceeds the current balance!");
        }
        return this;
    }
}
