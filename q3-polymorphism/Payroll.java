// Name: Abofour Ferdinard Kumi | ID: 22483364 | Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {

            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {

            return e.getName() + " sold GHS "
                    + commission.getSalesTotal();

        } else {

            return e.getName() + " is on a fixed amount.";
        }
    }
}
