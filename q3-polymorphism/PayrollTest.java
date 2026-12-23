// Name: Abofour Ferdinard Kumi | ID: 22483364 | Question 3

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Kofi", "EMP001", 5000),

                new HourlyEmployee("Ama", "EMP002", 25, 170),

                new CommissionEmployee("Yaw", "EMP003",
                        2000, 10000, 0.05),

                new Intern("Abena", "EMP004")
        };

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\nTotal Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n10% Bonus: GHS "
                + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus: GHS "
                + Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n===== STAFF DESCRIPTION =====");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
