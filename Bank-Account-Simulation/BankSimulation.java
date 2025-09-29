public class BankSimulation {
    public static void main(String[] args) {
        
        Account demoAccount = new Account("Aaryan Patidar", "ACC1001", 5000);

        demoAccount.deposit(2000);
        demoAccount.withdraw(1500);
        demoAccount.withdraw(7000); 
        demoAccount.deposit(-500);  

        demoAccount.showBalance();
        demoAccount.showTransactions();
    }
}