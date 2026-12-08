import reports.TransactionReport;
import transaction.Account;

public class BankingApp {
    public static void main(String[] args) {
        Account acc = new Account("ACC100245", 15000.00);
        TransactionReport report = new TransactionReport();

        boolean depStatus = acc.deposit(5000.00);
        report.generateReport(acc, "DEPOSIT", 5000.00, depStatus);

        System.out.println();

        boolean witStatus = acc.withdraw(4200.00);
        report.generateReport(acc, "WITHDRAWAL", 4200.00, witStatus);

        System.out.println();

        boolean failedWitStatus = acc.withdraw(50000.00);
        report.generateReport(acc, "WITHDRAWAL", 50000.00, failedWitStatus);
    }
}
