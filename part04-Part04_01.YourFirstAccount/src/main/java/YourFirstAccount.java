
public class YourFirstAccount {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // Write your program here
        Account ndamusAccount = new Account("Ndamu's account", 100.0);
        
        ndamusAccount.deposit(20.0);
        
                
        System.out.println("Balance: " + ndamusAccount);
    }
}
