package reports;

import transaction.Account;

public class TransactionReport {
    public void generateReport(Account account, String lastOperation, double amount, boolean success) {
        System.out.println("==========================================");
        System.out.println("           TRANSACTION REPORT             ");
        System.out.println("==========================================");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Operation      : " + lastOperation);
        System.out.printf("Amount         : Rs. %.2f%n", amount);
        System.out.println("Status         : " + (success ? "SUCCESS" : "FAILED"));
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
        System.out.println("==========================================");
    }
}
