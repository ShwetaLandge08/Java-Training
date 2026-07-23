public class SalaryApp {
    String employeeName;
    int employeeId;
    double basicSalary;
    String department;
    int yearsOfService;
    boolean isFullTime;
    char grade;


    //constants
    static final int HRA = 20;
    static final int DA = 15;
    static final int TAX = 10;
    static final int PF = 12;

    public static void main(String[] args) {
        SalaryApp salaryApp = new SalaryApp();
        salaryApp.employeeName = "Riya Sharma";
        salaryApp.employeeId = 2001;
        salaryApp.basicSalary = 35000;

        //Step 1
        //  Task: Create class SalaryApp with main(). Declare employeeName, employeeId,
        //  and basicSalary with correct names and print them.
        System.out.println("Employee Name : " + salaryApp.employeeName);
        System.out.println("Employee ID   : " + salaryApp.employeeId);
        System.out.println("Basic Salary  : " + salaryApp.basicSalary);

        salaryApp.department = "Engineering";
        salaryApp.isFullTime = true;
        salaryApp.grade = 'B';
        salaryApp.yearsOfService = 3;

        //Step 2
        // Task: Add department (String), yearsOfService (int), isFullTime (boolean), and grade (char). Print all seven fields.
        System.out.println("Name       : " + salaryApp.employeeName + "\n" +
                "ID         : " + salaryApp.employeeId + "\n" +
                "Dept       : " + salaryApp.department + "\n" +
                "Salary     : " + salaryApp.basicSalary + "\n" +
                "Years      : " + salaryApp.yearsOfService + "\n" +
                "Full-time  : " + salaryApp.isFullTime + "\n" +
                "Grade      : " + salaryApp.grade + "\n");

        //Step 3
        //  Task: Declare four constants for the rates. Calculate each allowance/deduction from basicSalary and print them.
        double hra = salaryApp.basicSalary * HRA / 100;
        double da = salaryApp.basicSalary * DA / 100;
        double tax = salaryApp.basicSalary * TAX / 100;
        double pf = salaryApp.basicSalary * PF / 100;

        System.out.println("HRA (20%) : " + hra);
        System.out.println("DA (15 %) : " + da);
        System.out.println("Tax (10%) : " + tax);
        System.out.println("PF  (12%) : " + pf);

        //Step 4
        //  Task: Calculate gross salary (basic + HRA + DA). Cast it to int for the payslip display.
        //  Add an int bonus and widen it to double.
        double grossSalary = salaryApp.basicSalary + hra + da;
        int grossSalaryCast = (int) grossSalary;

        System.out.println("Gross (exact) : " + grossSalary);
        System.out.println("Gross (whole) : " + grossSalaryCast);

        int bonus = 12000;
        System.out.println("Bonus " + (double) bonus);

        //Step 5
        //Task: Print the employee's name in uppercase as the payslip title.
        // Check name length, whether the department contains 'Eng', and greet using concatenation.
        System.out.println("===== PAYSLIP =====\n" +
                "Employee : " + salaryApp.employeeName.toUpperCase() + "\n" +
                "Dept     : " + salaryApp.department.toUpperCase() + "\n" +
                "Name Len : " + salaryApp.employeeName.length() + "\n" +
                "Is Eng? : " + salaryApp.department.contains("Eng") + "\n" +
                "Initial  : " + salaryApp.employeeName.charAt(0) + "\n" +
                "===================\n");

        //Step 6
        //Task: Declare a double array of 6 monthly salaries.
        // Print each with its month number using a for loop, then calculate and print the average.
        double[] salaries = {42000, 42000, 43500, 43500, 45000, 45000};
        double sum = 0;
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Month " + (i + 1) + ": Rs." + salaries[i]);
            sum += salaries[i];
        }
        System.out.println("Average  : Rs." + sum / salaries.length);

        //Step 7
        double calculatedGross = salaryApp.calculateGross(salaryApp.basicSalary);
        double calculatedDeductions = salaryApp.calculateDeductions(salaryApp.basicSalary);

        salaryApp.printPayslip(salaryApp.employeeName, calculatedGross, calculatedDeductions);

        //Step 8
        Employee employee = new Employee();
        //employee.employeeName --- error
        System.out.println(employee.getEmployeeName());
        System.out.println(employee.getBasicSalary());

        //Step 9
        Employee employee1 = new Employee("Riya Sharma", 35000, "Engineering");
        Employee employee2 = new Employee("Arjun Mehta", 25000, "Marketing");

        employee.printPayslip(employee1);
        employee.printPayslip(employee2);
    }

    //  Task: Write three methods: calculateGross() returns gross salary, calculateDeductions()
    //  returns total deductions, printPayslip() prints the full salary breakdown. Call all three from main().
    public double calculateGross(double basicSalary) {
        double hra = basicSalary * HRA / 100;
        double da = basicSalary * DA / 100;
        return basicSalary + hra + da;
    }

    public double calculateDeductions(double basicSalary) {
        double tax = basicSalary * TAX / 100;
        double pf = basicSalary * PF / 100;
        return tax + pf;
    }

    public void printPayslip(String employeeName, double grossSalary, double deduction) {
        System.out.println("--- " + employeeName + "---\n" +
                "Gross      : " + grossSalary + "\n" +
                "Deductions : " + deduction + "\n" +
                "Net Salary : " + (grossSalary - deduction) + "\n");
    }
}
