public class Account {
    private String accountNumber;
    private String pin;
    private String name;
    private double balance;

    // কনস্ট্রাক্টর (অ্যাকাউন্ট তৈরির সময় ডেটা সেট করার জন্য)
    public Account(String accountNumber, String pin, String name, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.name = name;
        this.balance = initialDeposit;
    }

    // Getters and Setters (সিকিউরিটির জন্য সরাসরি ভ্যারিয়েবল এক্সেস না করে মেথড ব্যবহার করা)
    public String getAccountNumber() { return accountNumber; }
    public String getPin() { return pin; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
}