public class BankAccount {
    //A class is a user-defined blueprint or template that defines the properties 
    // (attributes) and behaviors (methods)
    //object : s a specific, real-world instance created from that class.
    String accountNumber ;
    String OwnerName;
    double Balance;

    BankAccount(String OwnerName, String accountNumber, double Balance){
        this.OwnerName = OwnerName;
        this.accountNumber = accountNumber;
        this.Balance = Balance;
    }
    void deposit(double amount ){
        this.Balance += amount;
    }
    void withdraw(double amount ){
        if(amount < Balance){
            this.Balance -= amount;
        }
        else{
            System.out.println("Insufficient funds");
        }
    }
    void printDetails(){
        System.out.println("Username : "+ OwnerName);
        System.out.println("Account number : " + accountNumber);
        System.out.println("Current balance : " + Balance);
    }
}