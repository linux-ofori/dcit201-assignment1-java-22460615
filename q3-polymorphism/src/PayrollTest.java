public class PayrollTest{
    public static void main(String[] args){
        Employee emp1 = new Employee("Ama Mensah", "EMP001", 5000);
        Employee emp2 = new HourlyEmployee("Kwame Asare", "EMP002", 0, 20, 180);
        Employee emp3 = new CommissionEmployee("Akosua Boateng", "EMP003", 2000, 10000,2001,3);
        Employee emp4 = new Intern("Kofi Mensah", "EMP004");

        // Store all employees in an Employee array
        Employee[] staff = {emp1, emp2, emp3, emp4};

        System.out.println("===== EMPLOYEE DETAILS =====");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n===== TOTAL PAYROLL =====");

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.printf("10%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(emp1));

        System.out.printf("15%% Bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(emp1, 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
