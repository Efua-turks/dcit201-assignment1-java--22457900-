/*
 * Name: [Ewura Efua Besima Turkson]
 * Student ID: [22457900]
 * Question: Q3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Honey Rose", "ST001", 5000.00),
                new HourlyEmployee("Theodore Sinclair", "ST002", 25.00, 170),
                new CommissionEmployee("Janine Teagues", "ST003", 2000.00, 10000.00, 0.05),
                new Intern("Gregory Eddie", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEmployee descriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
