public class Employee {
    //Task: Move fields into an Employee class with private access.
    // Add public getters for name and salary. Try accessing the private field directly and observe the error.
    private String employeeName;
    private int employeeId;
    private double basicSalary;
    private String department;
    private int yearsOfService;
    private boolean isFullTime;
    private char grade;
    static int totalEmployeesCounter;

    //constants
    private static final int HRA = 20;
    private static final int DA = 15;
    private static final int TAX = 10;
    private static final int PF = 12;

    public Employee() {
    }

    public Employee(String employeeName, double basicSalary, String department) {
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        this.department = department;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public String getDepartment() {
        return department;
    }

    public void printPayslip(Employee employee) {
        double basicSalary = employee.getBasicSalary();
        double hra = basicSalary * HRA / 100;
        double da = basicSalary * DA / 100;
        double grossSalary = basicSalary + hra + da;

        double tax = basicSalary * TAX / 100;
        double pf = basicSalary * PF / 100;
        double deduction = tax + pf;

        System.out.println("Name  : " + employee.getEmployeeName() + "   |  Dept: " + employee.getDepartment() + "\n" +
                "Gross      : " + grossSalary + "\n" +
                "Deductions : " + deduction + "\n" +
                "Net Salary : " + (grossSalary - deduction) + "\n" +
                "------------------------------------");
    }
}
